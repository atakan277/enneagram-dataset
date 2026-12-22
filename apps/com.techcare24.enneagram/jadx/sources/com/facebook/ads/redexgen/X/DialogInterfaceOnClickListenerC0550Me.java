package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC0550Me implements DialogInterface.OnClickListener {
    public final /* synthetic */ C0734Th A00;

    public DialogInterfaceOnClickListenerC0550Me(C0734Th c0734Th) {
        this.A00 = c0734Th;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
    }
}
