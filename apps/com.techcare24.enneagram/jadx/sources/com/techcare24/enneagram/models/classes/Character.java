package com.techcare24.enneagram.models.classes;

import com.techcare24.enneagram.models.database.AppDatabase;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Character {
    private String advice;
    private String atWork;
    private String behavior;
    private String charName;
    private String description;
    private String feeling;
    private Long id;
    private String imageUrl;
    private String mbtiType;
    private int order;
    private String shortDescription;
    private String strengths;
    private String thinking;
    private String weaknesses;

    public static ArrayList<Character> parsingResponse(String response) {
        ArrayList<Character> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONObject(response).getJSONArray("values");
            if (jSONArray.length() > 0) {
                AppDatabase.getInstance().characterDAO().clearTable();
            }
            for (int i = 1; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                Character character = new Character();
                character.setId(Long.valueOf(jSONArray2.getLong(0)));
                character.setOrder(jSONArray2.getInt(1));
                character.setCharName(jSONArray2.getString(2));
                character.setShortDescription(jSONArray2.getString(3));
                character.setDescription(jSONArray2.getString(4));
                character.setStrengths(jSONArray2.getString(5));
                character.setWeaknesses(jSONArray2.getString(6));
                character.setThinking(jSONArray2.getString(7));
                character.setFeeling(jSONArray2.getString(8));
                character.setBehavior(jSONArray2.getString(9));
                character.setMbtiType(jSONArray2.getString(10));
                character.setAtWork(jSONArray2.getString(11));
                character.setAdvice(jSONArray2.getString(12));
                try {
                    character.setImageUrl(jSONArray2.getString(13));
                } catch (Exception unused) {
                }
                AppDatabase.getInstance().characterDAO().insert(character);
                arrayList.add(character);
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

    public String getCharName() {
        return this.charName;
    }

    public void setCharName(String charName) {
        this.charName = charName;
    }

    public String getShortDescription() {
        return this.shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStrengths() {
        return this.strengths;
    }

    public void setStrengths(String strengths) {
        this.strengths = strengths;
    }

    public String getWeaknesses() {
        return this.weaknesses;
    }

    public void setWeaknesses(String weaknesses) {
        this.weaknesses = weaknesses;
    }

    public String getThinking() {
        return this.thinking;
    }

    public void setThinking(String thinking) {
        this.thinking = thinking;
    }

    public String getFeeling() {
        return this.feeling;
    }

    public void setFeeling(String feeling) {
        this.feeling = feeling;
    }

    public String getBehavior() {
        return this.behavior;
    }

    public void setBehavior(String behavior) {
        this.behavior = behavior;
    }

    public String getMbtiType() {
        return this.mbtiType;
    }

    public void setMbtiType(String mbtiType) {
        this.mbtiType = mbtiType;
    }

    public String getAtWork() {
        return this.atWork;
    }

    public void setAtWork(String atWork) {
        this.atWork = atWork;
    }

    public String getAdvice() {
        return this.advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
