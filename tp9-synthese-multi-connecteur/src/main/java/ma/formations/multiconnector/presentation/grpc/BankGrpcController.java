package ma.formations.multiconnector.presentation.grpc;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import ma.formations.multiconnector.dtos.bankaccount.AddBankAccountRequest;
import ma.formations.multiconnector.dtos.bankaccount.AddBankAccountResponse;
import ma.formations.multiconnector.dtos.bankaccount.BankAccountDto;
import ma.formations.multiconnector.dtos.customer.*;
import ma.formations.multiconnector.dtos.transaction.AddWirerTransferRequest;
import ma.formations.multiconnector.dtos.transaction.AddWirerTransferResponse;
import ma.formations.multiconnector.dtos.transaction.GetTransactionListRequest;
import ma.formations.multiconnector.grpc.stub.Bank;
import ma.formations.multiconnector.grpc.stub.BankServiceGrpc;
import ma.formations.multiconnector.service.IBankAccountService;
import ma.formations.multiconnector.service.ICustomerService;
import ma.formations.multiconnector.service.ITransactionService;
import ma.formations.multiconnector.service.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.util.function.Supplier;

/** Spring Boot enregistre automatiquement ce bean aupres du serveur gRPC. */
@Component
@AllArgsConstructor
public class BankGrpcController extends BankServiceGrpc.BankServiceImplBase {
    private final ICustomerService customerService;
    private final IBankAccountService bankAccountService;
    private final ITransactionService transactionService;

    /** Envoie la reponse, ou une erreur gRPC INVALID_ARGUMENT si une regle metier n'est pas respectee. */
    private static <T> void reply(StreamObserver<T> observer, Supplier<T> response) {
        try {
            observer.onNext(response.get());
            observer.onCompleted();
        } catch (BusinessException e) {
            observer.onError(Status.INVALID_ARGUMENT.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void customers(Bank.CustomersRequest request, StreamObserver<Bank.CustomersResponse> observer) {
        reply(observer, () -> Bank.CustomersResponse.newBuilder()
                .addAllCustomers(customerService.getAllCustomers().stream().map(BankGrpcMapper::customer).toList())
                .build());
    }

    @Override
    public void customerByIdentity(Bank.CustomerByIdentityRequest request, StreamObserver<Bank.CustomerByIdentityResponse> observer) {
        reply(observer, () -> Bank.CustomerByIdentityResponse.newBuilder()
                .setCustomer(BankGrpcMapper.customer(customerService.getCustomByIdentity(request.getIdentityRef())))
                .build());
    }

    @Override
    public void createCustomer(Bank.CreateCustomerRequest request, StreamObserver<Bank.CreateCustomerResponse> observer) {
        reply(observer, () -> {
            AddCustomerResponse r = customerService.createCustomer(AddCustomerRequest.builder()
                    .username(request.getUsername()).identityRef(request.getIdentityRef())
                    .firstname(request.getFirstname()).lastname(request.getLastname()).build());
            return Bank.CreateCustomerResponse.newBuilder().setMessage(r.getMessage())
                    .setCustomer(BankGrpcMapper.customer(r.getId(), r.getUsername(), r.getIdentityRef(), r.getFirstname(), r.getLastname()))
                    .build();
        });
    }

    @Override
    public void updateCustomer(Bank.UpdateCustomerRequest request, StreamObserver<Bank.UpdateCustomerResponse> observer) {
        reply(observer, () -> {
            Bank.UpdatedCustomerDTO updated = request.getUpdatedCustomer();
            UpdateCustomerResponse r = customerService.updateCustomer(request.getIdentityRef(), UpdateCustomerRequest.builder()
                    .username(updated.getUsername()).firstname(updated.getFirstname()).lastname(updated.getLastname()).build());
            return Bank.UpdateCustomerResponse.newBuilder().setMessage(r.getMessage())
                    .setCustomer(BankGrpcMapper.customer(r.getId(), r.getUsername(), r.getIdentityRef(), r.getFirstname(), r.getLastname()))
                    .build();
        });
    }

    @Override
    public void deleteCustomer(Bank.DeleteCustomerRequest request, StreamObserver<Bank.DeleteCustomerResponse> observer) {
        reply(observer, () -> Bank.DeleteCustomerResponse.newBuilder()
                .setMessage(customerService.deleteCustomerByIdentityRef(request.getIdentityRef())).build());
    }

    @Override
    public void bankAccounts(Bank.BankAccountsRequest request, StreamObserver<Bank.BankAccountsResponse> observer) {
        reply(observer, () -> Bank.BankAccountsResponse.newBuilder()
                .addAllBankAccount(bankAccountService.getAllBankAccounts().stream().map(BankGrpcMapper::account).toList())
                .build());
    }

    @Override
    public void bankAccountByRib(Bank.BankAccountByRibRequest request, StreamObserver<Bank.BankAccountByRibResponse> observer) {
        reply(observer, () -> Bank.BankAccountByRibResponse.newBuilder()
                .setBankAccount(BankGrpcMapper.account(bankAccountService.getBankAccountByRib(request.getRib()))).build());
    }

    @Override
    public void addBankAccount(Bank.AddBankAccountRequest request, StreamObserver<Bank.AddBankAccountResponse> observer) {
        reply(observer, () -> {
            AddBankAccountResponse r = bankAccountService.saveBankAccount(AddBankAccountRequest.builder()
                    .rib(request.getRib()).amount(request.getAmount())
                    .customerIdentityRef(request.getCustomerIdentityRef()).build());
            return Bank.AddBankAccountResponse.newBuilder().setMessage(r.getMessage())
                    .setBankAccount(BankGrpcMapper.account(BankAccountDto.builder().id(r.getId()).rib(r.getRib()).amount(r.getAmount())
                            .createdAt(r.getCreatedAt()).accountStatus(r.getAccountStatus()).customer(r.getCustomer()).build()))
                    .build();
        });
    }

    @Override
    public void addWirerTransfer(Bank.AddWirerTransferRequest request, StreamObserver<Bank.AddWirerTransferResponse> observer) {
        reply(observer, () -> {
            AddWirerTransferResponse r = transactionService.wiredTransfer(AddWirerTransferRequest.builder()
                    .ribFrom(request.getRibFrom()).ribTo(request.getRibTo())
                    .amount(request.getAmount()).username(request.getUsername()).build());
            return Bank.AddWirerTransferResponse.newBuilder().setMessage(r.getMessage())
                    .setTransactionFrom(BankGrpcMapper.transaction(r.getTransactionFrom()))
                    .setTransactionTo(BankGrpcMapper.transaction(r.getTransactionTo()))
                    .build();
        });
    }

    @Override
    public void getTransactions(Bank.GetTransactionsRequest request, StreamObserver<Bank.GetTransactionsResponse> observer) {
        reply(observer, () -> Bank.GetTransactionsResponse.newBuilder()
                .addAllTransaction(transactionService.getTransactions(GetTransactionListRequest.builder()
                                .rib(request.getRib()).dateFrom(request.getDateFrom()).dateTo(request.getDateTo()).build())
                        .stream().map(BankGrpcMapper::transaction).toList())
                .build());
    }
}
