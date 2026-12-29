package model;


/** One prompt and its four choices. */
public class Question {
    private final String id;
    private final String subject;
    private final String prompt;
    private final String[] options;
    private final String answer;

    public Question(String id, String subject, String prompt, String[] options, String answer) {
        this.id = id;
        this.subject = subject;
        this.prompt = prompt;
        this.options = options;
        this.answer = answer;
    }

    public String getId() {
        return id;
    }

    public String getSubject() {
        return subject;
    }

    public String getPrompt() {
        return prompt;
    }

    public String[] getOptions() {
        return options;
    }

    public String getAnswer() {
        return answer;
    }

}
