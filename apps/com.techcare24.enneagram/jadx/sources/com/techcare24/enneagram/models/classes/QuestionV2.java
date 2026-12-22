package com.techcare24.enneagram.models.classes;

import com.techcare24.enneagram.models.database.AppDatabase;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class QuestionV2 {
    private String answer1Ar;
    private String answer1En;
    private String answer2Ar;
    private String answer2En;
    private int code1;
    private int code2;
    private Long id;
    private boolean isActive;
    private int order;
    private String questionTextAr;
    private String questionTextEn;

    public static ArrayList<QuestionV2> parsingResponse(String response) {
        ArrayList<QuestionV2> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONObject(response).getJSONArray("values");
            if (jSONArray.length() > 0) {
                AppDatabase.getInstance().questionV2DAO().clearTable();
            }
            for (int i = 1; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                QuestionV2 questionV2 = new QuestionV2();
                questionV2.setId(Long.valueOf(jSONArray2.getLong(0)));
                questionV2.setOrder(jSONArray2.getInt(1));
                questionV2.setQuestionTextAr(jSONArray2.getString(2));
                questionV2.setAnswer1Ar(jSONArray2.getString(3));
                questionV2.setAnswer2Ar(jSONArray2.getString(4));
                questionV2.setQuestionTextEn(jSONArray2.getString(5));
                questionV2.setAnswer1En(jSONArray2.getString(6));
                questionV2.setAnswer2En(jSONArray2.getString(7));
                questionV2.setCode1(jSONArray2.getInt(8));
                questionV2.setCode2(jSONArray2.getInt(9));
                questionV2.setActive(jSONArray2.getInt(10) > 0);
                AppDatabase.getInstance().questionV2DAO().insert(questionV2);
                arrayList.add(questionV2);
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

    public boolean isActive() {
        return this.isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    public String getQuestionTextAr() {
        return this.questionTextAr;
    }

    public void setQuestionTextAr(String questionTextAr) {
        this.questionTextAr = questionTextAr;
    }

    public String getAnswer1Ar() {
        return this.answer1Ar;
    }

    public void setAnswer1Ar(String answer1Ar) {
        this.answer1Ar = answer1Ar;
    }

    public String getAnswer2Ar() {
        return this.answer2Ar;
    }

    public void setAnswer2Ar(String answer2Ar) {
        this.answer2Ar = answer2Ar;
    }

    public String getQuestionTextEn() {
        return this.questionTextEn;
    }

    public void setQuestionTextEn(String questionTextEn) {
        this.questionTextEn = questionTextEn;
    }

    public String getAnswer1En() {
        return this.answer1En;
    }

    public void setAnswer1En(String answer1En) {
        this.answer1En = answer1En;
    }

    public String getAnswer2En() {
        return this.answer2En;
    }

    public void setAnswer2En(String answer2En) {
        this.answer2En = answer2En;
    }

    public int getCode1() {
        return this.code1;
    }

    public void setCode1(int code1) {
        this.code1 = code1;
    }

    public int getCode2() {
        return this.code2;
    }

    public void setCode2(int code2) {
        this.code2 = code2;
    }
}
