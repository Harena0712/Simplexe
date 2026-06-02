package service;

import java.util.List;

import DAO.ProblemeDAO;
import model.Probleme;

public class ProblemeService {
    public void save(Probleme probleme) throws Exception {
        ProblemeDAO problemeDAO = new ProblemeDAO();
        problemeDAO.insert(probleme);
    }
    public Probleme findById(int id) throws Exception {
        ProblemeDAO problemeDAO = new ProblemeDAO();
        return problemeDAO.findById(id);
    }

    public void update(Probleme probleme) throws Exception {
        ProblemeDAO problemeDAO = new ProblemeDAO();
        problemeDAO.update(probleme);
    }

    public void delete(int id) throws Exception {
        ProblemeDAO problemeDAO = new ProblemeDAO();
        problemeDAO.delete(id);
    }

    public List<Probleme> findAll() throws Exception {
        ProblemeDAO problemeDAO = new ProblemeDAO();
        return problemeDAO.findAll();
    }
}
