package com.techcare24.enneagram.models;

import androidx.lifecycle.LiveData;
import com.techcare24.enneagram.models.classes.Ads;
import com.techcare24.enneagram.models.classes.Advice;
import com.techcare24.enneagram.models.classes.Character;
import com.techcare24.enneagram.models.classes.MBTICharacter;
import com.techcare24.enneagram.models.classes.Question;
import com.techcare24.enneagram.models.classes.QuestionV2;
import com.techcare24.enneagram.models.classes.Wisdom;
import com.techcare24.enneagram.models.dao.AdsDAO;
import com.techcare24.enneagram.models.dao.AdviceDAO;
import com.techcare24.enneagram.models.dao.CharacterDAO;
import com.techcare24.enneagram.models.dao.MBTICharacterDAO;
import com.techcare24.enneagram.models.dao.QuestionDAO;
import com.techcare24.enneagram.models.dao.QuestionV2DAO;
import com.techcare24.enneagram.models.dao.WisdomDAO;
import com.techcare24.enneagram.models.database.AppDatabase;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MainRepository {
    private CharacterDAO characterDAO = AppDatabase.getInstance().characterDAO();
    private WisdomDAO wisdomDAO = AppDatabase.getInstance().wisdomDAO();
    private AdviceDAO adviceDAO = AppDatabase.getInstance().adviceDAO();
    private QuestionDAO questionDAO = AppDatabase.getInstance().questionDAO();
    private QuestionV2DAO questionV2DAO = AppDatabase.getInstance().questionV2DAO();
    private MBTICharacterDAO mbtiCharacterDAO = AppDatabase.getInstance().mbtiCharacter();
    private AdsDAO adsDAO = AppDatabase.getInstance().adsDAO();

    public LiveData<List<Question>> getQuestions() {
        return this.questionDAO.getQuestionList();
    }

    public LiveData<List<QuestionV2>> getQuestionsV2() {
        return this.questionV2DAO.getQuestionList();
    }

    public LiveData<List<Question>> getQuestionsByCode(int code, int count) {
        return this.questionDAO.getQuestionListByCode(code, count);
    }

    public LiveData<List<Character>> getAllCharacter() {
        return this.characterDAO.getCharactersList();
    }

    public LiveData<Wisdom> getTodayWisdomById(int id) {
        return this.wisdomDAO.getWisdomById(id);
    }

    public LiveData<Character> getCharacterById(long id) {
        return this.characterDAO.getCharacterById(Long.valueOf(id));
    }

    public LiveData<Advice> getTodayAdvice(int id) {
        return this.adviceDAO.getTodayAdvice(id);
    }

    public LiveData<List<MBTICharacter>> getAllCharacters() {
        return this.mbtiCharacterDAO.getCharactersList();
    }

    public LiveData<MBTICharacter> getMBTICharacterByCode(String code) {
        return this.mbtiCharacterDAO.getCharacterById(code);
    }

    public LiveData<List<Ads>> getAds() {
        return this.adsDAO.getAdsList();
    }
}
