package ma.project;

import ma.project.entities.Machine;
import ma.project.entities.Salle;
import ma.project.service.MachineService;
import ma.project.service.SalleService;

import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SalleService salleService = new SalleService();
        MachineService machineService = new MachineService();

        System.out.println("=== Création et lecture des salles ===");
        Salle s1 = new Salle(1, "A1", "Salle Informatique");
        Salle s2 = new Salle(2, "B2", "Salle Réseau");
        System.out.println("Ajout A1 : " + salleService.ajouter(s1));
        System.out.println("Ajout B2 : " + salleService.ajouter(s2));
        System.out.println("Nouvel ajout du même ID accepté ? " + salleService.ajouter(s1));
        for (Salle salle : salleService.getAll()) {
            System.out.println(salle);
        }

        System.out.println("\n=== Ajout des machines et filtrage dans A1 ===");
        Machine m1 = new Machine(1, "PC-DELL-01", new Date(), s1);
        Machine m2 = new Machine(2, "PC-HP-02", new Date(), s1);
        Machine m3 = new Machine(3, "SERV-IBM-01", new Date(), s2);
        System.out.println("Ajout m1, m2, m3 : " + machineService.ajouter(m1)
                + ", " + machineService.ajouter(m2) + ", " + machineService.ajouter(m3));
        printMachines(machineService.getMachinesBySalle(1));

        System.out.println("\n=== Mise à jour et suppression ===");
        Machine updated = new Machine(m1.getId(), "PC-DELL-PRO", m1.getDateAchat(), s1);
        System.out.println("Modification de m1 : " + machineService.modifier(updated));
        System.out.println("Recherche par ID 1 : " + machineService.getById(1));
        System.out.println("Suppression de m3 : " + machineService.supprimer(m3));
        System.out.println("Recherche par ID 3 : " + machineService.getById(3));
        System.out.println("Machines restantes :");
        printMachines(machineService.getAll());
        System.out.println("Machines dans B2 : " + machineService.getMachinesBySalle(2).size());
    }

    private static void printMachines(List<Machine> machines) {
        for (Machine machine : machines) {
            System.out.println(machine);
        }
    }
}
