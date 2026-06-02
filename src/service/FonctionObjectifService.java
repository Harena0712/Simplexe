package service;

import java.util.List;

import DAO.FonctionObjectifDAO;
import model.FonctionObjectif;

public class FonctionObjectifService {
    
    public void save(FonctionObjectif fonctionObjectif) throws Exception {
        FonctionObjectifDAO fonctionObjectifDAO = new FonctionObjectifDAO();
        fonctionObjectifDAO.insert(fonctionObjectif);
    }

    public FonctionObjectif findById(int id) throws Exception {
        FonctionObjectifDAO fonctionObjectifDAO = new FonctionObjectifDAO();
        return fonctionObjectifDAO.findById(id);
    }

    public void update(FonctionObjectif fonctionObjectif) throws Exception {
        FonctionObjectifDAO fonctionObjectifDAO = new FonctionObjectifDAO();
        fonctionObjectifDAO.update(fonctionObjectif);
    }

    public void delete(int id) throws Exception {
        FonctionObjectifDAO fonctionObjectifDAO = new FonctionObjectifDAO();
        fonctionObjectifDAO.delete(id);
    }

    public List<FonctionObjectif> findAll() throws Exception {
        FonctionObjectifDAO fonctionObjectifDAO = new FonctionObjectifDAO();
        return fonctionObjectifDAO.findAll();
    }

    public List<FonctionObjectif> findByIdProbleme(int idProbleme) throws Exception {
        FonctionObjectifDAO fonctionObjectifDAO = new FonctionObjectifDAO();
        return fonctionObjectifDAO.findByIdProbleme(idProbleme);
    }
}