package net.time4j.format;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public interface PluralProvider {
    PluralRules load(Locale locale, NumberType numberType);
}
