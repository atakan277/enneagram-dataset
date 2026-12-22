package com.techcare24.enneagram.models.classes;

import com.techcare24.enneagram.models.database.AppDatabase;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Question {
    private int code;
    private Long id;
    private boolean isActive;
    private int order;
    private String questionText;

    public static ArrayList<Question> parsingResponse(String response) {
        ArrayList<Question> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONObject(response).getJSONArray("values");
            if (jSONArray.length() > 0) {
                AppDatabase.getInstance().questionDAO().clearTable();
            }
            for (int i = 1; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                Question question = new Question();
                question.setId(Long.valueOf(jSONArray2.getLong(0)));
                question.setOrder(jSONArray2.getInt(1));
                question.setQuestionText(jSONArray2.getString(2));
                question.setCode(jSONArray2.getInt(3));
                question.setActive(jSONArray2.getInt(4) > 0);
                AppDatabase.getInstance().questionDAO().insert(question);
                arrayList.add(question);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public String getQuestionText() {
        return this.questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public boolean isActive() {
        return this.isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }
}
