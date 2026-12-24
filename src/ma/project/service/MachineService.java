package ma.project.service;

import ma.project.dao.IDao;
import ma.project.dao.ListeDao;
import ma.project.entities.Machine;
import ma.project.entities.Salle;

import java.util.ArrayList;
import java.util.List;

public class MachineService implements IService<Machine> {
    private final IDao<Machine> dao = new ListeDao<>();

    @Override
    public boolean ajouter(Machine machine) {
        if (!dao.create(machine)) {
            return false;
        }
        if (machine.getSalle() != null) {
            machine.getSalle().getMachines().add(machine);
        }
        return true;
    }

    @Override
    public boolean modifier(Machine machine) {
        if (machine == null) {
            return false;
        }
        Machine previous = dao.getById(machine.getId());
        if (!dao.update(machine)) {
            return false;
        }
        updateRoom(previous.getSalle(), previous, machine);
        return true;
    }

    @Override
    public boolean supprimer(Machine machine) {
        if (machine == null) {
            return false;
        }
        Machine existing = dao.getById(machine.getId());
        if (!dao.delete(machine)) {
            return false;
        }
        updateRoom(existing.getSalle(), existing, null);
        return true;
    }

    @Override
    public Machine getById(int id) {
        return dao.getById(id);
    }

    @Override
    public List<Machine> getAll() {
        return dao.getAll();
    }

    public List<Machine> getMachinesBySalle(int salleId) {
        List<Machine> resultat = new ArrayList<>();
        for (Machine machine : dao.getAll()) {
            if (machine.getSalle() != null && machine.getSalle().getId() == salleId) {
                resultat.add(machine);
            }
        }
        return resultat;
    }

    private void updateRoom(Salle previousRoom, Machine previousMachine, Machine replacement) {
        if (previousRoom != null) {
            previousRoom.getMachines().remove(previousMachine);
        }
        if (replacement != null && replacement.getSalle() != null) {
            replacement.getSalle().getMachines().add(replacement);
        }
    }
}
