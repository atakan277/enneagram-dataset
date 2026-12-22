package com.techcare24.enneagram;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.databinding.ActivityCharacterDetailsBindingImpl;
import com.techcare24.enneagram.databinding.ActivityCharactersBindingImpl;
import com.techcare24.enneagram.databinding.ActivityCharactersTypesBindingImpl;
import com.techcare24.enneagram.databinding.ActivityMbticharacterBindingImpl;
import com.techcare24.enneagram.databinding.ActivityMbticharactersListBindingImpl;
import com.techcare24.enneagram.databinding.ActivityPreTestBindingImpl;
import com.techcare24.enneagram.databinding.ActivityTestBindingImpl;
import com.techcare24.enneagram.databinding.ActivityTestResultBindingImpl;
import com.techcare24.enneagram.databinding.ActivityTestResultV2BindingImpl;
import com.techcare24.enneagram.databinding.ActivityWhatIsEnneagramBindingImpl;
import com.techcare24.enneagram.databinding.ContentMainBindingImpl;
import com.techcare24.enneagram.databinding.ItemAdsBindingImpl;
import com.techcare24.enneagram.databinding.ItemCharacterBindingImpl;
import com.techcare24.enneagram.databinding.ItemMbtiCharacterBindingImpl;
import com.techcare24.enneagram.databinding.ItemQuestionBindingImpl;
import com.techcare24.enneagram.databinding.ItemResultBindingImpl;
import com.techcare24.enneagram.databinding.ItemSimpleBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYCHARACTERDETAILS = 1;
    private static final int LAYOUT_ACTIVITYCHARACTERS = 2;
    private static final int LAYOUT_ACTIVITYCHARACTERSTYPES = 3;
    private static final int LAYOUT_ACTIVITYMBTICHARACTER = 4;
    private static final int LAYOUT_ACTIVITYMBTICHARACTERSLIST = 5;
    private static final int LAYOUT_ACTIVITYPRETEST = 6;
    private static final int LAYOUT_ACTIVITYTEST = 7;
    private static final int LAYOUT_ACTIVITYTESTRESULT = 8;
    private static final int LAYOUT_ACTIVITYTESTRESULTV2 = 9;
    private static final int LAYOUT_ACTIVITYWHATISENNEAGRAM = 10;
    private static final int LAYOUT_CONTENTMAIN = 11;
    private static final int LAYOUT_ITEMADS = 12;
    private static final int LAYOUT_ITEMCHARACTER = 13;
    private static final int LAYOUT_ITEMMBTICHARACTER = 14;
    private static final int LAYOUT_ITEMQUESTION = 15;
    private static final int LAYOUT_ITEMRESULT = 16;
    private static final int LAYOUT_ITEMSIMPLE = 17;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(17);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.activity_character_details, 1);
        sparseIntArray.put(R.layout.activity_characters, 2);
        sparseIntArray.put(R.layout.activity_characters_types, 3);
        sparseIntArray.put(R.layout.activity_mbticharacter, 4);
        sparseIntArray.put(R.layout.activity_mbticharacters_list, 5);
        sparseIntArray.put(R.layout.activity_pre_test, 6);
        sparseIntArray.put(R.layout.activity_test, 7);
        sparseIntArray.put(R.layout.activity_test_result, 8);
        sparseIntArray.put(R.layout.activity_test_result_v2, 9);
        sparseIntArray.put(R.layout.activity_what_is_enneagram, 10);
        sparseIntArray.put(R.layout.content_main, 11);
        sparseIntArray.put(R.layout.item_ads, 12);
        sparseIntArray.put(R.layout.item_character, 13);
        sparseIntArray.put(R.layout.item_mbti_character, 14);
        sparseIntArray.put(R.layout.item_question, 15);
        sparseIntArray.put(R.layout.item_result, 16);
        sparseIntArray.put(R.layout.item_simple, 17);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent component, View view, int layoutId) {
        int i = INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId);
        if (i <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i) {
            case 1:
                if ("layout/activity_character_details_0".equals(tag)) {
                    return new ActivityCharacterDetailsBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_character_details is invalid. Received: " + tag);
            case 2:
                if ("layout/activity_characters_0".equals(tag)) {
                    return new ActivityCharactersBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_characters is invalid. Received: " + tag);
            case 3:
                if ("layout/activity_characters_types_0".equals(tag)) {
                    return new ActivityCharactersTypesBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_characters_types is invalid. Received: " + tag);
            case 4:
                if ("layout/activity_mbticharacter_0".equals(tag)) {
                    return new ActivityMbticharacterBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_mbticharacter is invalid. Received: " + tag);
            case 5:
                if ("layout/activity_mbticharacters_list_0".equals(tag)) {
                    return new ActivityMbticharactersListBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_mbticharacters_list is invalid. Received: " + tag);
            case 6:
                if ("layout/activity_pre_test_0".equals(tag)) {
                    return new ActivityPreTestBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_pre_test is invalid. Received: " + tag);
            case 7:
                if ("layout/activity_test_0".equals(tag)) {
                    return new ActivityTestBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_test is invalid. Received: " + tag);
            case 8:
                if ("layout/activity_test_result_0".equals(tag)) {
                    return new ActivityTestResultBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_test_result is invalid. Received: " + tag);
            case 9:
                if ("layout/activity_test_result_v2_0".equals(tag)) {
                    return new ActivityTestResultV2BindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_test_result_v2 is invalid. Received: " + tag);
            case 10:
                if ("layout/activity_what_is_enneagram_0".equals(tag)) {
                    return new ActivityWhatIsEnneagramBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for activity_what_is_enneagram is invalid. Received: " + tag);
            case 11:
                if ("layout/content_main_0".equals(tag)) {
                    return new ContentMainBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for content_main is invalid. Received: " + tag);
            case 12:
                if ("layout/item_ads_0".equals(tag)) {
                    return new ItemAdsBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for item_ads is invalid. Received: " + tag);
            case 13:
                if ("layout/item_character_0".equals(tag)) {
                    return new ItemCharacterBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for item_character is invalid. Received: " + tag);
            case 14:
                if ("layout/item_mbti_character_0".equals(tag)) {
                    return new ItemMbtiCharacterBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for item_mbti_character is invalid. Received: " + tag);
            case 15:
                if ("layout/item_question_0".equals(tag)) {
                    return new ItemQuestionBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for item_question is invalid. Received: " + tag);
            case 16:
                if ("layout/item_result_0".equals(tag)) {
                    return new ItemResultBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for item_result is invalid. Received: " + tag);
            case 17:
                if ("layout/item_simple_0".equals(tag)) {
                    return new ItemSimpleBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for item_simple is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent component, View[] views, int layoutId) {
        if (views == null || views.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId) <= 0 || views[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String tag) {
        Integer num;
        if (tag == null || (num = InnerLayoutIdLookup.sKeys.get(tag)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int localId) {
        return InnerBrLookup.sKeys.get(localId);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(4);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "ads");
            sparseArray.put(2, "callback");
            sparseArray.put(3, "question");
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(17);
            sKeys = map;
            map.put("layout/activity_character_details_0", Integer.valueOf(R.layout.activity_character_details));
            map.put("layout/activity_characters_0", Integer.valueOf(R.layout.activity_characters));
            map.put("layout/activity_characters_types_0", Integer.valueOf(R.layout.activity_characters_types));
            map.put("layout/activity_mbticharacter_0", Integer.valueOf(R.layout.activity_mbticharacter));
            map.put("layout/activity_mbticharacters_list_0", Integer.valueOf(R.layout.activity_mbticharacters_list));
            map.put("layout/activity_pre_test_0", Integer.valueOf(R.layout.activity_pre_test));
            map.put("layout/activity_test_0", Integer.valueOf(R.layout.activity_test));
            map.put("layout/activity_test_result_0", Integer.valueOf(R.layout.activity_test_result));
            map.put("layout/activity_test_result_v2_0", Integer.valueOf(R.layout.activity_test_result_v2));
            map.put("layout/activity_what_is_enneagram_0", Integer.valueOf(R.layout.activity_what_is_enneagram));
            map.put("layout/content_main_0", Integer.valueOf(R.layout.content_main));
            map.put("layout/item_ads_0", Integer.valueOf(R.layout.item_ads));
            map.put("layout/item_character_0", Integer.valueOf(R.layout.item_character));
            map.put("layout/item_mbti_character_0", Integer.valueOf(R.layout.item_mbti_character));
            map.put("layout/item_question_0", Integer.valueOf(R.layout.item_question));
            map.put("layout/item_result_0", Integer.valueOf(R.layout.item_result));
            map.put("layout/item_simple_0", Integer.valueOf(R.layout.item_simple));
        }
    }
}
