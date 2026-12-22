package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0944ac implements InterfaceC01906v {
    public static String[] A01 = {"b1sQJ", "SIF58uGHe7qyLmHU2z0R0", "OwOBv3ZEKz2Te88ibAl3d47J53q2OGoK", "esWFBpscKVup9jNI8XCXNCETTdpqRq5Z", "zivB8", "FBi4O7QrEsFNvdqkgZ6MOGJI", "H45EAoAIvQ1szMaGMHC8haArjN6", "w12X6M1S0qfh4A3JJ2wkr2WlTLMqdjE1"};
    public final /* synthetic */ C0940aY A00;

    public C0944ac(C0940aY c0940aY) {
        this.A00 = c0940aY;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (this.A00.A01 != null) {
            C0940aY c0940aY = this.A00;
            return c0940aY.A08(c0940aY.A01.publicSourceDir);
        }
        C0940aY c0940aY2 = this.A00;
        String[] strArr = A01;
        if (strArr[4].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[4] = "DiCvH";
        strArr2[0] = "OWYZT";
        return c0940aY2.A07(AnonymousClass76.A07);
    }
}
