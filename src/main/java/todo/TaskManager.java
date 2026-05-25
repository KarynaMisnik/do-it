package todo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import todo.config.HibernateUtil;
import org.hibernate.Transaction;
import todo.Category;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private final SessionFactory factory;

    public TaskManager() {

        factory = HibernateUtil.getSessionFactory();

    }

    // CREATE
    public void add(Task task) {

        Session session = factory.openSession();

        try {
            session.beginTransaction();

            System.out.println("TRYING TO ADD TASK: " + task.getTitle());

            // =========================
            // USER
            // =========================
            User user = session.get(User.class, 1);

            if (user == null) {
                user = new User("Default User");
                session.persist(user);
            }

            task.setUser(user);

            // =========================
            // PRIORITY
            // =========================
            if (task.getPriority() != null) {

                String level = task.getPriority().getLevel();

                Priority p = session.createQuery(
                        "from Priority where level = :level", Priority.class)
                        .setParameter("level", level)
                        .uniqueResult();

                if (p == null) {
                    p = new Priority(level);
                    session.persist(p);
                }

                task.setPriority(p);
            }

            // =========================
            // CATEGORY
            // =========================
            List<Category> safeCategories = new ArrayList<>();

            for (Category c : task.getCategories()) {

                Category existing = session.createQuery(
                        "from Category where name = :name", Category.class)
                        .setParameter("name", c.getName())
                        .uniqueResult();

                if (existing == null) {
                    session.persist(c);
                    safeCategories.add(c);
                } else {
                    safeCategories.add(existing);
                }
            }

            task.setCategories(safeCategories);

            // =========================
            // SAVE TASK
            // =========================
            session.persist(task);

            session.getTransaction().commit();

            System.out.println("TASK ADDED OK");

        } catch (Exception e) {
            System.out.println("ERROR WHILE ADDING:");
            e.printStackTrace();
            session.getTransaction().rollback(); // IMPORTANT FIX
        } finally {
            session.close();
        }

    }

    // READ
    public ArrayList<Task> getTasks() {
        try (Session session = factory.openSession()) {
            Transaction transaction = session.beginTransaction();

            try {
                List<Task> result = session
                        .createQuery("from Task", Task.class)
                        .getResultList();
                transaction.commit();

                return new ArrayList<>(result);
            } catch (Exception e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }
        }
    }

    // UPDATE
    public void update(Task task) {
        try (Session session = factory.openSession()) {
            Transaction transaction = session.beginTransaction();

            try {
                session.merge(task);
                transaction.commit();
            } catch (Exception e) {
                if (transaction.isActive()) {

                }
                throw e;
            }
        }

    }

    // DELETE
    public void remove(Task task) {
        try (Session session = factory.openSession()) {
            Transaction transaction = session.beginTransaction();

            try {
                Task t = session.get(Task.class, task.getId());

                if (t != null) {
                    session.remove(t);
                }
                transaction.commit();
            } catch (Exception e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }
        }
    }

    // ADD A COMMENT
    public void addCommentToTask(int taskId, String text) {
        try (Session session = factory.openSession()) {
            Transaction transaction = session.beginTransaction();

            try {
                Task task = session.get(Task.class, taskId);

                if (task != null) {
                    Comment comment = new Comment(text);
                    task.addComment(comment);

                    session.persist(task);
                }
                transaction.commit();
            } catch (Exception e) {
                if (transaction.isActive())
                    ;
                {
                    transaction.rollback();
                }
                throw e;
            }
        }
    }
}