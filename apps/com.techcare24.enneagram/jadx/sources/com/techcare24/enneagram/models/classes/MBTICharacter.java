package com.techcare24.enneagram.models.classes;

import com.techcare24.enneagram.models.database.AppDatabase;
import com.techcare24.enneagram.utils.Keys;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MBTICharacter {
    private String advices;
    private String atWork;
    private String beStronger;
    private String bestJobs;
    private String charCode;
    private String charName;
    private String description;
    private String expectedProblems;
    private String friend;
    private String imageUrl;
    private String inventors;
    private int order;
    private String overview;
    private String parent;
    private String partner;
    private String relationship;
    private String strengths;
    private String weaknesses;

    public static ArrayList<MBTICharacter> parsingResponse(String response) {
        ArrayList<MBTICharacter> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONObject(response).getJSONArray("values");
            if (jSONArray.length() > 0) {
                AppDatabase.getInstance().mbtiCharacter().clearTable();
            }
            for (int i = 1; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                MBTICharacter mBTICharacter = new MBTICharacter();
                mBTICharacter.setOrder(jSONArray2.getInt(0));
                mBTICharacter.setCharCode(jSONArray2.getString(1));
                mBTICharacter.setCharName(jSONArray2.getString(2));
                mBTICharacter.setDescription(jSONArray2.getString(3));
                mBTICharacter.setOverview(jSONArray2.getString(4));
                mBTICharacter.setRelationship(jSONArray2.getString(5));
                mBTICharacter.setParent(jSONArray2.getString(6));
                mBTICharacter.setFriend(jSONArray2.getString(7));
                mBTICharacter.setStrengths(jSONArray2.getString(8));
                mBTICharacter.setWeaknesses(jSONArray2.getString(9));
                mBTICharacter.setAtWork(jSONArray2.getString(10));
                mBTICharacter.setBestJobs(jSONArray2.getString(11));
                mBTICharacter.setInventors(jSONArray2.getString(12));
                mBTICharacter.setBeStronger(jSONArray2.getString(13));
                mBTICharacter.setExpectedProblems(jSONArray2.getString(14));
                mBTICharacter.setAdvices(jSONArray2.getString(15));
                mBTICharacter.setImageUrl(jSONArray2.getString(16));
                mBTICharacter.setPartner(jSONArray2.getString(17));
                if (i == 1) {
                    try {
                        Keys.images_from_url = jSONArray2.getInt(18) > 0;
                        Keys.images_from_url = false;
                    } catch (Exception unused) {
                    }
                }
                AppDatabase.getInstance().mbtiCharacter().insert(mBTICharacter);
                arrayList.add(mBTICharacter);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public String getCharCode() {
        return this.charCode;
    }

    public void setCharCode(String charCode) {
        this.charCode = charCode;
    }

    public String getCharName() {
        return this.charName;
    }

    public void setCharName(String charName) {
        this.charName = charName;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOverview() {
        return this.overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String getRelationship() {
        return this.relationship;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
    }

    public String getParent() {
        return this.parent;
    }

    public void setParent(String parent) {
        this.parent = parent;
    }

    public String getFriend() {
        return this.friend;
    }

    public void setFriend(String friend) {
        this.friend = friend;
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

    public String getAtWork() {
        return this.atWork;
    }

    public void setAtWork(String atWork) {
        this.atWork = atWork;
    }

    public String getBestJobs() {
        return this.bestJobs;
    }

    public void setBestJobs(String bestJobs) {
        this.bestJobs = bestJobs;
    }

    public String getInventors() {
        return this.inventors;
    }

    public void setInventors(String inventors) {
        this.inventors = inventors;
    }

    public String getBeStronger() {
        return this.beStronger;
    }

    public void setBeStronger(String beStronger) {
        this.beStronger = beStronger;
    }

    public String getExpectedProblems() {
        return this.expectedProblems;
    }

    public void setExpectedProblems(String expectedProblems) {
        this.expectedProblems = expectedProblems;
    }

    public String getAdvices() {
        return this.advices;
    }

    public void setAdvices(String advices) {
        this.advices = advices;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public String getPartner() {
        return this.partner;
    }

    public void setPartner(String partner) {
        this.partner = partner;
    }
}
