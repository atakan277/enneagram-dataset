package com.facebook.ads.redexgen.X;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0953al implements InterfaceC01906v {
    public final /* synthetic */ C0940aY A00;

    public C0953al(C0940aY c0940aY) {
        this.A00 = c0940aY;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() throws PackageManager.NameNotFoundException, NoSuchAlgorithmException, CertificateException {
        Signature[] signatureArr = this.A00.A00.getPackageManager().getPackageInfo(this.A00.A00.getPackageName(), 64).signatures;
        HashMap map = new HashMap();
        for (int i = 0; i < signatureArr.length; i++) {
            map.put(Integer.valueOf(i), new C0941aZ(signatureArr[i]));
        }
        return this.A00.A05(map);
    }
}
