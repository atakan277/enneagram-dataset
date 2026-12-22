package com.techcare24.enneagram.models.classes;

import com.techcare24.enneagram.models.database.AppDatabase;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wisdom {
    private Long id;
    private String title;

    public static ArrayList<Wisdom> parsingResponse(String response) {
        ArrayList<Wisdom> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONObject(response).getJSONArray("values");
            if (jSONArray.length() > 0) {
                AppDatabase.getInstance().wisdomDAO().clearTable();
            }
            for (int i = 1; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                Wisdom wisdom = new Wisdom();
                wisdom.setId(Long.valueOf(jSONArray2.getLong(0)));
                wisdom.setTitle(jSONArray2.getString(1));
                AppDatabase.getInstance().wisdomDAO().insert(wisdom);
                arrayList.add(wisdom);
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

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
