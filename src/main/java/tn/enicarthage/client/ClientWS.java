package tn.enicarthage.client;

import java.util.List;

import proxy.BanqueService;
import proxy.BanqueWS;
import proxy.Compte;

/**
 * Client Java qui consomme le web service BanqueWS via le proxy généré par wsimport.
 * Le serveur (SOAP2026 / ServerJWS) doit être lancé avant.
 */
public class ClientWS {

    public static void main(String[] args) {
        // créer le middleware (proxy SOAP)
        BanqueService stub = new BanqueWS().getBanqueServicePort();

        System.out.println("Le montant converti est : " + stub.convert(4500));

        Compte c = stub.getCompte(3);
        System.out.println(c.getCode());
        System.out.println(c.getSolde());

        System.out.println("Liste des comptes :");
        List<Compte> comptes = stub.getComptes();
        for (Compte cp : comptes) {
            System.out.println("  code=" + cp.getCode() + ", solde=" + cp.getSolde());
        }
    }
}
