package com.mcommandes.dao;

import com.mcommandes.model.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandesDao extends JpaRepository<Commande, Integer> {
}
