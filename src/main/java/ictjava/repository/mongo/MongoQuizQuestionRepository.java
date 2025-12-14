package ictjava.repository.mongo;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import ictjava.model.QuizQuestion;
import ictjava.repository.QuizQuestionRepository;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class MongoQuizQuestionRepository implements QuizQuestionRepository {

    private final MongoCollection<Document> collection;

    public MongoQuizQuestionRepository() {
        MongoDatabase database = MongoConnection.getDatabase();
        this.collection = database.getCollection("quiz_questions");
    }

    @Override
    public void save(QuizQuestion question) {
        Document doc = new Document()
                .append("id", question.getId())
                .append("questionText", question.getQuestionText())
                .append("optionA", question.getOptionA())
                .append("optionB", question.getOptionB())
                .append("optionC", question.getOptionC())
                .append("optionD", question.getOptionD())
                .append("correctAnswer", question.getCorrectAnswer());

        collection.insertOne(doc);
    }

    @Override
    public QuizQuestion findById(int id) {
        Document doc = collection.find(eq("id", id)).first();
        if (doc == null) return null;

        return documentToQuestion(doc);
    }

    @Override
    public List<QuizQuestion> findAll() {
        List<QuizQuestion> questions = new ArrayList<>();
        for (Document doc : collection.find()) {
            questions.add(documentToQuestion(doc));
        }
        return questions;
    }

    @Override
    public void update(QuizQuestion question) {
        Document updated = new Document("$set",
                new Document("questionText", question.getQuestionText())
                        .append("optionA", question.getOptionA())
                        .append("optionB", question.getOptionB())
                        .append("optionC", question.getOptionC())
                        .append("optionD", question.getOptionD())
                        .append("correctAnswer", question.getCorrectAnswer())
        );

        collection.updateOne(eq("id", question.getId()), updated);
    }

    @Override
    public void deleteById(int id) {
        collection.deleteOne(eq("id", id));
    }

    private QuizQuestion documentToQuestion(Document doc) {
        return new QuizQuestion(
                doc.getInteger("id"),
                doc.getString("questionText"),
                doc.getString("optionA"),
                doc.getString("optionB"),
                doc.getString("optionC"),
                doc.getString("optionD"),
                doc.getString("correctAnswer")
        );
    }
}