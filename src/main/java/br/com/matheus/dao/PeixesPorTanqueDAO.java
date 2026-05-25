package br.com.matheus.dao;

import br.com.matheus.model.Peixe;
import jakarta.persistence.EntityManager;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PeixesPorTanqueDAO {

    public Map<Peixe, Integer> buscarPeixesComQuantidade(Integer tanqueId) {
        EntityManager em = new PeixeDAO().getEm();
        try {
            List<Object[]> resultado = em.createQuery(
                "SELECT ic.peixe, SUM(ic.quantidade) " +
                "FROM ItemCompra ic " +
                "WHERE ic.tanque.id = :tid " +
                "GROUP BY ic.peixe",
                Object[].class)
                .setParameter("tid", tanqueId)
                .getResultList();

            Map<Peixe, Integer> mapa = new LinkedHashMap<>();
            for (Object[] row : resultado) {
                Peixe peixe = (Peixe) row[0];
                int quantidade = ((Number) row[1]).intValue();
                mapa.put(peixe, quantidade);
            }
            return mapa;
        } finally {
            em.close();
        }
    }
}