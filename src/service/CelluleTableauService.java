package service;

import java.util.*;

import DAO.CelluleTableauDAO;
import model.CelluleTableau;

public class CelluleTableauService {
    public void save(CelluleTableau celluleTableau) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        celluleTableauDAO.insert(celluleTableau);
    }

    public CelluleTableau findById(int id) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findById(id);
    }

    public void update(CelluleTableau celluleTableau) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        celluleTableauDAO.update(celluleTableau);
    }

    public void delete(int id) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        celluleTableauDAO.delete(id);
    }

    public List<CelluleTableau> findAll() throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findAll();
    }

    public List<CelluleTableau> findByLigneZ(int idTableau) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findByLigneZ(idTableau);
    }

    public List<CelluleTableau> findByLigneNonZ(int idTableau, int colonne) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findByLigneNonZ(idTableau, colonne);
    }

    public List<Double> findSecondMembre(int idTableau) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findSecondMembre(idTableau);
    }

    public List<CelluleTableau> findByIdTableauSimplexe(int idTableau) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findByIdTableauSimplexe(idTableau);
    }

    public Map<String, Double> findNomVariableValeurByIdTableau(int idTableau) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findNomVariableValeurByIdTableau(idTableau);
    }

    public Map<String, Double> findValeurbByVariableBase(int idTableau) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findValeurbByVariableBase(idTableau);
    }
    
    public List<String> findVariableBaseByIdTableau(int idTableau) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findVariableBaseByIdTableau(idTableau);
    }

    public List<CelluleTableau> findByIdTableauSimplexeWithoutA(int idTableau) throws Exception {
        CelluleTableauDAO celluleTableauDAO = new CelluleTableauDAO();
        return celluleTableauDAO.findByIdTableauSimplexeWithoutA(idTableau);
    }
}