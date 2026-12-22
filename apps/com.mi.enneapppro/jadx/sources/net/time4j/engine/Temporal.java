package net.time4j.engine;

/* JADX INFO: loaded from: classes4.dex */
public interface Temporal<C> {
    boolean isAfter(C c);

    boolean isBefore(C c);

    boolean isSimultaneous(C c);
}
