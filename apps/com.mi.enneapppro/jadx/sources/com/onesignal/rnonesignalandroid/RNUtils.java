package com.onesignal.rnonesignalandroid;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.onesignal.core.internal.database.impl.OneSignalDbContract;
import com.onesignal.inAppMessages.IInAppMessage;
import com.onesignal.inAppMessages.IInAppMessageClickEvent;
import com.onesignal.inAppMessages.IInAppMessageClickResult;
import com.onesignal.inAppMessages.IInAppMessageDidDismissEvent;
import com.onesignal.inAppMessages.IInAppMessageDidDisplayEvent;
import com.onesignal.inAppMessages.IInAppMessageWillDismissEvent;
import com.onesignal.inAppMessages.IInAppMessageWillDisplayEvent;
import com.onesignal.notifications.INotification;
import com.onesignal.notifications.INotificationClickEvent;
import com.onesignal.notifications.INotificationClickResult;
import com.onesignal.notifications.internal.common.NotificationConstants;
import com.onesignal.user.state.UserChangedState;
import com.onesignal.user.state.UserState;
import com.onesignal.user.subscriptions.PushSubscriptionChangedState;
import com.onesignal.user.subscriptions.PushSubscriptionState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class RNUtils {
    public static WritableMap convertHashMapToWritableMap(HashMap<String, Object> map) throws JSONException {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                writableMapCreateMap.putString(key, (String) value);
            } else if (value instanceof Boolean) {
                writableMapCreateMap.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                writableMapCreateMap.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Double) {
                writableMapCreateMap.putDouble(key, ((Double) value).doubleValue());
            } else if (value instanceof Float) {
                writableMapCreateMap.putDouble(key, ((Float) value).doubleValue());
            } else if (value instanceof Long) {
                writableMapCreateMap.putDouble(key, ((Long) value).doubleValue());
            } else if (value instanceof HashMap) {
                writableMapCreateMap.putMap(key, convertHashMapToWritableMap((HashMap) value));
            } else {
                writableMapCreateMap.putNull(key);
            }
        }
        return writableMapCreateMap;
    }

    public static HashMap<String, Object> convertNotificationClickEventToMap(INotificationClickEvent iNotificationClickEvent) throws JSONException {
        HashMap map = new HashMap();
        HashMap<String, Object> map2 = new HashMap<>();
        HashMap<String, Object> mapConvertNotificationToMap = convertNotificationToMap(iNotificationClickEvent.getNotification());
        INotificationClickResult result = iNotificationClickEvent.getResult();
        map.put(NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, result.getActionId());
        map.put("url", result.getUrl());
        map2.put(OneSignalDbContract.NotificationTable.TABLE_NAME, mapConvertNotificationToMap);
        map2.put("result", map);
        return map2;
    }

    public static HashMap<String, Object> convertNotificationToMap(INotification iNotification) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        map.put(NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, Integer.valueOf(iNotification.getAndroidNotificationId()));
        if (iNotification.getGroupedNotifications() != null) {
            map.put("groupKey", iNotification.getGroupKey());
            map.put("groupMessage", iNotification.getGroupMessage());
            map.put("groupedNotifications", iNotification.getGroupedNotifications());
        }
        map.put("notificationId", iNotification.getNotificationId());
        map.put("title", iNotification.getTitle());
        if (iNotification.getBody() != null) {
            map.put(SDKConstants.PARAM_A2U_BODY, iNotification.getBody());
        }
        if (iNotification.getSmallIcon() != null) {
            map.put("smallIcon", iNotification.getSmallIcon());
        }
        if (iNotification.getLargeIcon() != null) {
            map.put("largeIcon", iNotification.getLargeIcon());
        }
        if (iNotification.getBigPicture() != null) {
            map.put("bigPicture", iNotification.getBigPicture());
        }
        if (iNotification.getSmallIconAccentColor() != null) {
            map.put("smallIconAccentColor", iNotification.getSmallIconAccentColor());
        }
        if (iNotification.getLaunchURL() != null) {
            map.put("launchURL", iNotification.getLaunchURL());
        }
        if (iNotification.getSound() != null) {
            map.put("sound", iNotification.getSound());
        }
        if (iNotification.getLedColor() != null) {
            map.put("ledColor", iNotification.getLedColor());
        }
        map.put("lockScreenVisibility", Integer.valueOf(iNotification.getLockScreenVisibility()));
        if (iNotification.getGroupKey() != null) {
            map.put("groupKey", iNotification.getGroupKey());
        }
        if (iNotification.getGroupMessage() != null) {
            map.put("groupMessage", iNotification.getGroupMessage());
        }
        if (iNotification.getFromProjectNumber() != null) {
            map.put("fromProjectNumber", iNotification.getFromProjectNumber());
        }
        if (iNotification.getCollapseId() != null) {
            map.put("collapseId", iNotification.getCollapseId());
        }
        map.put("priority", Integer.valueOf(iNotification.getPriority()));
        if (iNotification.getAdditionalData() != null && iNotification.getAdditionalData().length() > 0) {
            map.put("additionalData", convertJSONObjectToHashMap(iNotification.getAdditionalData()));
        }
        if (iNotification.getActionButtons() != null) {
            map.put("actionButtons", iNotification.getActionButtons());
        }
        map.put("rawPayload", iNotification.getRawPayload());
        return map;
    }

    private static HashMap<String, Object> convertInAppMessageToMap(IInAppMessage iInAppMessage) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("messageId", iInAppMessage.getMessageId());
        return map;
    }

    public static HashMap<String, Object> convertInAppMessageWillDisplayEventToMap(IInAppMessageWillDisplayEvent iInAppMessageWillDisplayEvent) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", convertInAppMessageToMap(iInAppMessageWillDisplayEvent.getMessage()));
        return map;
    }

    public static HashMap<String, Object> convertInAppMessageDidDisplayEventToMap(IInAppMessageDidDisplayEvent iInAppMessageDidDisplayEvent) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", convertInAppMessageToMap(iInAppMessageDidDisplayEvent.getMessage()));
        return map;
    }

    public static HashMap<String, Object> convertInAppMessageWillDismissEventToMap(IInAppMessageWillDismissEvent iInAppMessageWillDismissEvent) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", convertInAppMessageToMap(iInAppMessageWillDismissEvent.getMessage()));
        return map;
    }

    public static HashMap<String, Object> convertInAppMessageDidDismissEventToMap(IInAppMessageDidDismissEvent iInAppMessageDidDismissEvent) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", convertInAppMessageToMap(iInAppMessageDidDismissEvent.getMessage()));
        return map;
    }

    public static HashMap<String, Object> convertInAppMessageClickEventToMap(IInAppMessageClickEvent iInAppMessageClickEvent) {
        HashMap map = new HashMap();
        HashMap<String, Object> map2 = new HashMap<>();
        IInAppMessageClickResult result = iInAppMessageClickEvent.getResult();
        map.put(NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, result.getActionId());
        map.put("urlTarget", result.getUrlTarget());
        map.put("url", result.getUrl());
        map.put("closingMessage", Boolean.valueOf(result.getClosingMessage()));
        map2.put("result", map);
        map2.put("message", convertInAppMessageToMap(iInAppMessageClickEvent.getMessage()));
        return map2;
    }

    public static HashMap<String, Object> convertPushSubscriptionStateToMap(PushSubscriptionState pushSubscriptionState) {
        HashMap<String, Object> map = new HashMap<>();
        if (pushSubscriptionState.getToken() != null && !pushSubscriptionState.getToken().isEmpty()) {
            map.put("token", pushSubscriptionState.getToken());
        } else {
            map.put("token", JSONObject.NULL);
        }
        if (pushSubscriptionState.getId() != null && !pushSubscriptionState.getId().isEmpty()) {
            map.put("id", pushSubscriptionState.getId());
        } else {
            map.put("id", JSONObject.NULL);
        }
        map.put("optedIn", Boolean.valueOf(pushSubscriptionState.getOptedIn()));
        return map;
    }

    public static HashMap<String, Object> convertUserStateToMap(UserState userState) {
        HashMap<String, Object> map = new HashMap<>();
        if (userState.getExternalId() != null && !userState.getExternalId().isEmpty()) {
            map.put("externalId", userState.getExternalId());
        } else {
            map.put("externalId", JSONObject.NULL);
        }
        if (userState.getOnesignalId() != null && !userState.getOnesignalId().isEmpty()) {
            map.put("onesignalId", userState.getOnesignalId());
        } else {
            map.put("onesignalId", JSONObject.NULL);
        }
        return map;
    }

    public static HashMap<String, Object> convertPushSubscriptionChangedStateToMap(PushSubscriptionChangedState pushSubscriptionChangedState) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("current", convertPushSubscriptionStateToMap(pushSubscriptionChangedState.getCurrent()));
        map.put("previous", convertPushSubscriptionStateToMap(pushSubscriptionChangedState.getPrevious()));
        return map;
    }

    public static HashMap<String, Object> convertUserChangedStateToMap(UserChangedState userChangedState) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("current", convertUserStateToMap(userChangedState.getCurrent()));
        return map;
    }

    public static HashMap<String, Object> convertJSONObjectToHashMap(JSONObject jSONObject) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        if (jSONObject != null && jSONObject != JSONObject.NULL) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.isNull(next)) {
                    Object objConvertJSONObjectToHashMap = jSONObject.get(next);
                    if (objConvertJSONObjectToHashMap instanceof JSONArray) {
                        objConvertJSONObjectToHashMap = convertJSONArrayToList((JSONArray) objConvertJSONObjectToHashMap);
                    } else if (objConvertJSONObjectToHashMap instanceof JSONObject) {
                        objConvertJSONObjectToHashMap = convertJSONObjectToHashMap((JSONObject) objConvertJSONObjectToHashMap);
                    }
                    map.put(next, objConvertJSONObjectToHashMap);
                }
            }
        }
        return map;
    }

    public static Collection<String> convertReadableArrayIntoStringCollection(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : readableArray.toArrayList()) {
            if (obj instanceof String) {
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }

    public static HashMap<String, String> convertReadableMapIntoStringMap(ReadableMap readableMap) {
        HashMap<String, String> map = new HashMap<>();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (readableMap.getType(strNextKey) == ReadableType.String) {
                map.put(strNextKey, readableMap.getString(strNextKey));
            }
        }
        return map;
    }

    public static HashMap<String, Object> convertPermissionToMap(boolean z) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("permission", Boolean.valueOf(z));
        return map;
    }

    private static List<Object> convertJSONArrayToList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objConvertJSONObjectToHashMap = jSONArray.get(i);
            if (objConvertJSONObjectToHashMap instanceof JSONArray) {
                objConvertJSONObjectToHashMap = convertJSONArrayToList((JSONArray) objConvertJSONObjectToHashMap);
            } else if (objConvertJSONObjectToHashMap instanceof JSONObject) {
                objConvertJSONObjectToHashMap = convertJSONObjectToHashMap((JSONObject) objConvertJSONObjectToHashMap);
            }
            arrayList.add(objConvertJSONObjectToHashMap);
        }
        return arrayList;
    }
}
