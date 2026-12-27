package ma.formations.multiconnector.presentation.grpc;

import ma.formations.multiconnector.dtos.bankaccount.BankAccountDto;
import ma.formations.multiconnector.dtos.customer.CustomerDto;
import ma.formations.multiconnector.dtos.transaction.TransactionDto;
import ma.formations.multiconnector.grpc.stub.Bank;

import java.util.function.Consumer;

/**
 * Conversion DTO -> messages protobuf.
 * Ecrite a la main : ModelMapper (utilise dans le document) remplit les champs prives des builders,
 * ce qui n'est plus compatible avec les versions recentes de protobuf. Un champ null est laisse vide.
 */
final class BankGrpcMapper {
    private BankGrpcMapper() {
    }

    private static <T> void set(T value, Consumer<T> setter) {
        if (value != null) {
            setter.accept(value);
        }
    }

    static Bank.CustomerDTO customer(CustomerDto dto) {
        return customer(dto.getId(), dto.getUsername(), dto.getIdentityRef(), dto.getFirstname(), dto.getLastname());
    }

    static Bank.CustomerDTO customer(Long id, String username, String identityRef, String firstname, String lastname) {
        Bank.CustomerDTO.Builder builder = Bank.CustomerDTO.newBuilder();
        set(id, builder::setId);
        set(username, builder::setUsername);
        set(identityRef, builder::setIdentityRef);
        set(firstname, builder::setFirstname);
        set(lastname, builder::setLastname);
        return builder.build();
    }

    static Bank.BankAccountDto account(BankAccountDto dto) {
        Bank.BankAccountDto.Builder builder = Bank.BankAccountDto.newBuilder();
        set(dto.getId(), builder::setId);
        set(dto.getRib(), builder::setRib);
        set(dto.getAmount(), builder::setAmount);
        set(dto.getCreatedAt(), builder::setCreatedAt);
        set(dto.getAccountStatus(), status -> builder.setAccountStatus(status.name()));
        set(dto.getCustomer(), customer -> builder.setCustomer(customer(customer)));
        return builder.build();
    }

    static Bank.TransactionDto transaction(TransactionDto dto) {
        Bank.TransactionDto.Builder builder = Bank.TransactionDto.newBuilder();
        set(dto.getCreatedAt(), builder::setCreatedAt);
        set(dto.getTransactionType(), type -> builder.setTransactionType(type.toString()));
        set(dto.getAmount(), builder::setAmount);
        set(dto.getBankAccount(), account -> builder.setBankAccount(account(account)));
        set(dto.getUser(), user -> {
            Bank.UserDto.Builder userBuilder = Bank.UserDto.newBuilder();
            set(user.getUsername(), userBuilder::setUsername);
            set(user.getFirstname(), userBuilder::setFirstname);
            set(user.getLastname(), userBuilder::setLastname);
            builder.setUser(userBuilder);
        });
        return builder.build();
    }
}
