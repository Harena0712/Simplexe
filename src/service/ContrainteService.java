package service;

import java.util.List;

import DAO.ContrainteDAO;
import model.CoefficientContrainte;
import model.Contrainte;

public class ContrainteService {

    private CoefficientContrainteService coefficientContrainteService = new CoefficientContrainteService();

    public void save(Contrainte contrainte) throws Exception {
        ContrainteDAO contrainteDAO = new ContrainteDAO();
        contrainteDAO.insert(contrainte);
    }

    public Contrainte findById(int id) throws Exception {
        ContrainteDAO contrainteDAO = new ContrainteDAO();
        return contrainteDAO.findById(id);
    }

    public void update(Contrainte contrainte) throws Exception {
        ContrainteDAO contrainteDAO = new ContrainteDAO();
        contrainteDAO.update(contrainte);
    }

    public void delete(int id) throws Exception {
        ContrainteDAO contrainteDAO = new ContrainteDAO();
        contrainteDAO.delete(id);
    }

    public List<Contrainte> findAll() throws Exception {
        ContrainteDAO contrainteDAO = new ContrainteDAO();
        return contrainteDAO.findAll();
    }

    public List<Contrainte> findByidProbleme(int idProbleme) throws Exception {
        ContrainteDAO contrainteDAO = new ContrainteDAO();
        return contrainteDAO.findByidProbleme(idProbleme);
    }

    public boolean is2Phase(int idProbleme) throws Exception {
        ContrainteDAO contrainteDAO = new ContrainteDAO();
        List<Contrainte> contraintes = contrainteDAO.findByidProbleme(idProbleme);

        changeSigneContrainte(contraintes);

        boolean deuxPhases = false;

        for (Contrainte c : contraintes) {
            if (c.getTypeContrainte().equals(">=") || c.getTypeContrainte().equals("=")) {
                deuxPhases = true;
                break;
            }
        }
        return deuxPhases;
    }

    public void changeSigneContrainte(List<Contrainte> contraintes) throws Exception {
        for (Contrainte c : contraintes) {
            if (c.getSecondMembre() < 0) {
                c.setSecondMembre(-c.getSecondMembre()); 

                if (c.getTypeContrainte().equals("<=")) {
                    c.setTypeContrainte(">=");
                }
                else if (c.getTypeContrainte().equals(">=")) {
                    c.setTypeContrainte("<=");
                }
            }
        }

        for (Contrainte c : contraintes) {
            List<CoefficientContrainte> coefficient = coefficientContrainteService.findByIdContrainte(c.getId());
            for (CoefficientContrainte cc : coefficient) {
                cc.setCoefficient(-cc.getCoefficient());
            }
        }
    }
}