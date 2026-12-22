package com.mozartit.ninepersonalty;

/* JADX INFO: loaded from: classes2.dex */
public class ItemDetails {
    private int CoinNumber;
    private int CrownNumber;
    private int FaceNumber;
    private String NickName;
    private String Value;
    private String rank;

    public String getRank() {
        return this.rank;
    }

    public void setRank(String str) {
        this.rank = str;
    }

    public int getFaceNumber() {
        return this.FaceNumber;
    }

    public void setFaceNumber(int i) {
        this.FaceNumber = i;
    }

    public int getCoinNumber() {
        return this.CoinNumber;
    }

    public void setCoinNumber(int i) {
        this.CoinNumber = i;
    }

    public int getCrownNumber() {
        return this.CrownNumber;
    }

    public void setCrownNumber(int i) {
        this.CrownNumber = i;
    }

    public String getNickName() {
        return this.NickName;
    }

    public void setNickName(String str) {
        this.NickName = str;
    }

    public String getValue() {
        return this.Value;
    }

    public void setValue(String str) {
        this.Value = str;
    }
}
