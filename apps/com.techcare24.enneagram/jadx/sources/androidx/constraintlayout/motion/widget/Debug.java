package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Debug {
    public static void logStack(String tag, String msg, int n) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(n, stackTrace.length - 1);
        String strConcat = " ";
        for (int i = 1; i <= iMin; i++) {
            StackTraceElement stackTraceElement = stackTrace[i];
            String fileName = stackTrace[i].getFileName();
            int lineNumber = stackTrace[i].getLineNumber();
            String methodName = stackTrace[i].getMethodName();
            StringBuilder sb = new StringBuilder(String.valueOf(fileName).length() + 16 + String.valueOf(methodName).length());
            sb.append(".(");
            sb.append(fileName);
            sb.append(":");
            sb.append(lineNumber);
            sb.append(") ");
            sb.append(methodName);
            String string = sb.toString();
            strConcat = String.valueOf(strConcat).concat(" ");
            StringBuilder sb2 = new StringBuilder(String.valueOf(msg).length() + String.valueOf(strConcat).length() + String.valueOf(string).length() + String.valueOf(strConcat).length());
            sb2.append(msg);
            sb2.append(strConcat);
            sb2.append(string);
            sb2.append(strConcat);
            Log.v(tag, sb2.toString());
        }
    }

    public static void printStack(String msg, int n) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(n, stackTrace.length - 1);
        String strConcat = " ";
        for (int i = 1; i <= iMin; i++) {
            StackTraceElement stackTraceElement = stackTrace[i];
            String fileName = stackTrace[i].getFileName();
            int lineNumber = stackTrace[i].getLineNumber();
            StringBuilder sb = new StringBuilder(String.valueOf(fileName).length() + 16);
            sb.append(".(");
            sb.append(fileName);
            sb.append(":");
            sb.append(lineNumber);
            sb.append(") ");
            String string = sb.toString();
            strConcat = String.valueOf(strConcat).concat(" ");
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder(String.valueOf(msg).length() + String.valueOf(strConcat).length() + String.valueOf(string).length() + String.valueOf(strConcat).length());
            sb2.append(msg);
            sb2.append(strConcat);
            sb2.append(string);
            sb2.append(strConcat);
            printStream.println(sb2.toString());
        }
    }

    public static String getName(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static void dumpPoc(Object obj) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        int lineNumber = stackTraceElement.getLineNumber();
        StringBuilder sb = new StringBuilder(String.valueOf(fileName).length() + 15);
        sb.append(".(");
        sb.append(fileName);
        sb.append(":");
        sb.append(lineNumber);
        sb.append(")");
        String string = sb.toString();
        Class<?> cls = obj.getClass();
        PrintStream printStream = System.out;
        String name = cls.getName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 35 + String.valueOf(name).length());
        sb2.append(string);
        sb2.append("------------- ");
        sb2.append(name);
        sb2.append(" --------------------");
        printStream.println(sb2.toString());
        for (Field field : cls.getFields()) {
            try {
                Object obj2 = field.get(obj);
                if (field.getName().startsWith("layout_constraint") && ((!(obj2 instanceof Integer) || !obj2.toString().equals("-1")) && ((!(obj2 instanceof Integer) || !obj2.toString().equals("0")) && ((!(obj2 instanceof Float) || !obj2.toString().equals("1.0")) && (!(obj2 instanceof Float) || !obj2.toString().equals("0.5")))))) {
                    PrintStream printStream2 = System.out;
                    String name2 = field.getName();
                    String strValueOf = String.valueOf(obj2);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 5 + String.valueOf(name2).length() + String.valueOf(strValueOf).length());
                    sb3.append(string);
                    sb3.append("    ");
                    sb3.append(name2);
                    sb3.append(" ");
                    sb3.append(strValueOf);
                    printStream2.println(sb3.toString());
                }
            } catch (IllegalAccessException unused) {
            }
        }
        PrintStream printStream3 = System.out;
        String simpleName = cls.getSimpleName();
        StringBuilder sb4 = new StringBuilder(String.valueOf(string).length() + 35 + String.valueOf(simpleName).length());
        sb4.append(string);
        sb4.append("------------- ");
        sb4.append(simpleName);
        sb4.append(" --------------------");
        printStream3.println(sb4.toString());
    }

    public static String getName(Context context, int id) {
        if (id == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(id);
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder(12);
            sb.append("?");
            sb.append(id);
            return sb.toString();
        }
    }

    public static String getName(Context context, int[] id) {
        String string;
        try {
            int length = id.length;
            StringBuilder sb = new StringBuilder(12);
            sb.append(length);
            sb.append("[");
            String string2 = sb.toString();
            int i = 0;
            while (i < id.length) {
                String strValueOf = String.valueOf(string2);
                String str = i == 0 ? "" : " ";
                String strConcat = str.length() != 0 ? strValueOf.concat(str) : new String(strValueOf);
                try {
                    string = context.getResources().getResourceEntryName(id[i]);
                } catch (Resources.NotFoundException unused) {
                    int i2 = id[i];
                    StringBuilder sb2 = new StringBuilder(14);
                    sb2.append("? ");
                    sb2.append(i2);
                    sb2.append(" ");
                    string = sb2.toString();
                }
                String strValueOf2 = String.valueOf(strConcat);
                String strValueOf3 = String.valueOf(string);
                string2 = strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
                i++;
            }
            return String.valueOf(string2).concat("]");
        } catch (Exception e) {
            Log.v("DEBUG", e.toString());
            return "UNKNOWN";
        }
    }

    public static String getState(MotionLayout layout, int stateId) {
        return getState(layout, stateId, -1);
    }

    public static String getState(MotionLayout layout, int stateId, int len) {
        int length;
        if (stateId == -1) {
            return "UNDEFINED";
        }
        String resourceEntryName = layout.getContext().getResources().getResourceEntryName(stateId);
        if (len == -1) {
            return resourceEntryName;
        }
        if (resourceEntryName.length() > len) {
            resourceEntryName = resourceEntryName.replaceAll("([^_])[aeiou]+", "$1");
        }
        return (resourceEntryName.length() <= len || (length = resourceEntryName.replaceAll("[^_]", "").length()) <= 0) ? resourceEntryName : resourceEntryName.replaceAll(String.valueOf(CharBuffer.allocate((resourceEntryName.length() - len) / length).toString().replace((char) 0, '.')).concat("_"), "_");
    }

    public static String getActionType(MotionEvent event) {
        int action = event.getAction();
        for (Field field : MotionEvent.class.getFields()) {
            try {
                if (Modifier.isStatic(field.getModifiers()) && field.getType().equals(Integer.TYPE) && field.getInt(null) == action) {
                    return field.getName();
                }
            } catch (IllegalAccessException unused) {
            }
        }
        return "---";
    }

    public static String getLocation() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        int lineNumber = stackTraceElement.getLineNumber();
        StringBuilder sb = new StringBuilder(String.valueOf(fileName).length() + 15);
        sb.append(".(");
        sb.append(fileName);
        sb.append(":");
        sb.append(lineNumber);
        sb.append(")");
        return sb.toString();
    }

    public static String getLoc() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        int lineNumber = stackTraceElement.getLineNumber();
        String methodName = stackTraceElement.getMethodName();
        StringBuilder sb = new StringBuilder(String.valueOf(fileName).length() + 18 + String.valueOf(methodName).length());
        sb.append(".(");
        sb.append(fileName);
        sb.append(":");
        sb.append(lineNumber);
        sb.append(") ");
        sb.append(methodName);
        sb.append("()");
        return sb.toString();
    }

    public static String getLocation2() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        String fileName = stackTraceElement.getFileName();
        int lineNumber = stackTraceElement.getLineNumber();
        StringBuilder sb = new StringBuilder(String.valueOf(fileName).length() + 15);
        sb.append(".(");
        sb.append(fileName);
        sb.append(":");
        sb.append(lineNumber);
        sb.append(")");
        return sb.toString();
    }

    public static String getCallFrom(int n) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[n + 2];
        String fileName = stackTraceElement.getFileName();
        int lineNumber = stackTraceElement.getLineNumber();
        StringBuilder sb = new StringBuilder(String.valueOf(fileName).length() + 15);
        sb.append(".(");
        sb.append(fileName);
        sb.append(":");
        sb.append(lineNumber);
        sb.append(")");
        return sb.toString();
    }

    public static void dumpLayoutParams(ViewGroup layout, String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        int lineNumber = stackTraceElement.getLineNumber();
        StringBuilder sb = new StringBuilder(String.valueOf(fileName).length() + 18 + String.valueOf(str).length());
        sb.append(".(");
        sb.append(fileName);
        sb.append(":");
        sb.append(lineNumber);
        sb.append(") ");
        sb.append(str);
        sb.append("  ");
        String string = sb.toString();
        int childCount = layout.getChildCount();
        PrintStream printStream = System.out;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 21);
        sb2.append(str);
        sb2.append(" children ");
        sb2.append(childCount);
        printStream.println(sb2.toString());
        for (int i = 0; i < childCount; i++) {
            View childAt = layout.getChildAt(i);
            PrintStream printStream2 = System.out;
            String name = getName(childAt);
            StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 5 + String.valueOf(name).length());
            sb3.append(string);
            sb3.append("     ");
            sb3.append(name);
            printStream2.println(sb3.toString());
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            for (Field field : layoutParams.getClass().getFields()) {
                try {
                    Object obj = field.get(layoutParams);
                    if (field.getName().contains("To") && !obj.toString().equals("-1")) {
                        PrintStream printStream3 = System.out;
                        String name2 = field.getName();
                        String strValueOf = String.valueOf(obj);
                        StringBuilder sb4 = new StringBuilder(String.valueOf(string).length() + 8 + String.valueOf(name2).length() + String.valueOf(strValueOf).length());
                        sb4.append(string);
                        sb4.append("       ");
                        sb4.append(name2);
                        sb4.append(" ");
                        sb4.append(strValueOf);
                        printStream3.println(sb4.toString());
                    }
                } catch (IllegalAccessException unused) {
                }
            }
        }
    }

    public static void dumpLayoutParams(ViewGroup.LayoutParams param, String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        int lineNumber = stackTraceElement.getLineNumber();
        StringBuilder sb = new StringBuilder(String.valueOf(fileName).length() + 18 + String.valueOf(str).length());
        sb.append(".(");
        sb.append(fileName);
        sb.append(":");
        sb.append(lineNumber);
        sb.append(") ");
        sb.append(str);
        sb.append("  ");
        String string = sb.toString();
        PrintStream printStream = System.out;
        String name = param.getClass().getName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 28 + String.valueOf(name).length());
        sb2.append(" >>>>>>>>>>>>>>>>>>. dump ");
        sb2.append(string);
        sb2.append("  ");
        sb2.append(name);
        printStream.println(sb2.toString());
        for (Field field : param.getClass().getFields()) {
            try {
                Object obj = field.get(param);
                String name2 = field.getName();
                if (name2.contains("To") && !obj.toString().equals("-1")) {
                    PrintStream printStream2 = System.out;
                    String strValueOf = String.valueOf(obj);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 8 + String.valueOf(name2).length() + String.valueOf(strValueOf).length());
                    sb3.append(string);
                    sb3.append("       ");
                    sb3.append(name2);
                    sb3.append(" ");
                    sb3.append(strValueOf);
                    printStream2.println(sb3.toString());
                }
            } catch (IllegalAccessException unused) {
            }
        }
        PrintStream printStream3 = System.out;
        String strValueOf2 = String.valueOf(string);
        printStream3.println(strValueOf2.length() != 0 ? " <<<<<<<<<<<<<<<<< dump ".concat(strValueOf2) : new String(" <<<<<<<<<<<<<<<<< dump "));
    }
}
