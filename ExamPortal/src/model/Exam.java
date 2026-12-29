package model;

import java.util.ArrayList;

/** The fixed practice paper. */
public class Exam {
    private final String id;
    private final String title;
    private final ArrayList<Question> questions;

    public Exam(String id, String title, ArrayList<Question> questions) {
        this.id = id;
        this.title = title;
        this.questions = questions;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int maximum() {
        return questions.size();
    }

    public Question question(int index) {
        return questions.get(index);
    }
}
