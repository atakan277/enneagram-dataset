package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class S3 extends AbstractC01294l {

    @Nullable
    @DoNotStrip
    public AbstractC0671Qv A00;
    public C0672Qw A01;

    @Nullable
    public C0672Qw A02;
    public final int A03;
    public final SparseBooleanArray A04;
    public final C0852Xy A05;
    public final AB A06;

    public S3(AB ab, SparseBooleanArray sparseBooleanArray, C0672Qw c0672Qw, int i, C0852Xy c0852Xy) {
        super(ab);
        this.A05 = c0852Xy;
        this.A06 = ab;
        this.A04 = sparseBooleanArray;
        this.A01 = c0672Qw;
        this.A03 = i;
    }

    private void A08(InterfaceC0480Jh interfaceC0480Jh, MK mk, String str, C0624Pa c0624Pa) {
        if (this.A04.get(c0624Pa.A02())) {
            return;
        }
        C0672Qw c0672Qw = this.A02;
        if (c0672Qw != null) {
            c0672Qw.A0V();
            this.A02 = null;
        }
        this.A00 = new S5(this, str, c0624Pa, interfaceC0480Jh, c0624Pa.A04(), mk);
        this.A02 = new C0672Qw(this.A06, 10, new WeakReference(this.A00), this.A05);
        this.A02.A0Y(false);
        this.A02.A0W(100);
        this.A02.A0X(100);
        this.A06.setOnAssetsLoadedListener(new S4(this, c0624Pa));
    }

    public final void A0l(C0624Pa c0624Pa, InterfaceC0480Jh interfaceC0480Jh, C7U c7u, MK mk, String str, int i, int i2, int i3) {
        int iA02 = c0624Pa.A02();
        this.A06.setTag(-1593835536, Integer.valueOf(iA02));
        this.A06.setupNativeCtaExtension(c0624Pa);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i, -2);
        int i4 = iA02 == 0 ? i3 : i2;
        if (iA02 < this.A03 - 1) {
            i3 = i2;
        }
        marginLayoutParams.setMargins(i4, 0, i3, 0);
        String strA07 = c0624Pa.A03().A0D().A07();
        String strA08 = c0624Pa.A03().A0D().A08();
        this.A06.setIsVideo(!TextUtils.isEmpty(strA08));
        if (this.A06.A0i()) {
            this.A06.setVideoPlaceholderUrl(strA07);
            this.A06.setVideoUrl(c7u.A0S(strA08));
        } else {
            this.A06.setImageUrl(strA07);
        }
        this.A06.setLayoutParams(marginLayoutParams);
        this.A06.A0j(c0624Pa.A04());
        A08(interfaceC0480Jh, mk, str, c0624Pa);
    }

    public final void A0m(C0672Qw c0672Qw) {
        this.A01 = c0672Qw;
    }
}
