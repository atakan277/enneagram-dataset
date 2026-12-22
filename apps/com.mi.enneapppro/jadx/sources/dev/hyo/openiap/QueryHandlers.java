package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÄ\t\u0012&\b\u0002\u0010\u0002\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006\u0012=\b\u0002\u0010\u0007\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u000e\u0012;\b\u0002\u0010\u000f\u001a5\b\u0001\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u0013\u0012I\b\u0002\u0010\u0014\u001aC\b\u0001\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u0018\u0012,\b\u0002\u0010\u0019\u001a&\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u001a\u0012(\b\u0002\u0010\u001b\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u001d\u0012C\b\u0002\u0010\u001e\u001a=\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\u001f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b( \u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\"\u0012;\b\u0002\u0010#\u001a5\b\u0001\u0012\u0013\u0012\u00110$¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`&\u0012;\b\u0002\u0010'\u001a5\b\u0001\u0012\u0013\u0012\u00110(¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b()\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`+\u0012,\b\u0002\u0010,\u001a&\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`-\u0012(\b\u0002\u0010.\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`0\u0012(\b\u0002\u00101\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`2\u0012&\b\u0002\u00103\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`4\u0012&\b\u0002\u00105\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`6\u0012=\b\u0002\u00107\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`8\u0012C\b\u0002\u00109\u001a=\b\u0001\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`:\u0012&\b\u0002\u0010;\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`<\u0012;\b\u0002\u0010=\u001a5\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(>\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`?\u0012;\b\u0002\u0010@\u001a5\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`A\u0012=\b\u0002\u0010B\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`C\u0012A\b\u0002\u0010D\u001a;\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`F\u0012;\b\u0002\u0010G\u001a5\b\u0001\u0012\u0013\u0012\u00110H¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b( \u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`J¢\u0006\u0004\bK\u0010LJ,\u0010g\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0002\u0010NJC\u0010h\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u000eHÆ\u0003¢\u0006\u0002\u0010QJA\u0010i\u001a5\b\u0001\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u0013HÆ\u0003¢\u0006\u0002\u0010QJO\u0010j\u001aC\b\u0001\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u0018HÆ\u0003¢\u0006\u0002\u0010QJ2\u0010k\u001a&\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u001aHÆ\u0003¢\u0006\u0002\u0010NJ.\u0010l\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u001dHÆ\u0003¢\u0006\u0002\u0010NJI\u0010m\u001a=\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\u001f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b( \u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\"HÆ\u0003¢\u0006\u0002\u0010QJA\u0010n\u001a5\b\u0001\u0012\u0013\u0012\u00110$¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`&HÆ\u0003¢\u0006\u0002\u0010QJA\u0010o\u001a5\b\u0001\u0012\u0013\u0012\u00110(¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b()\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`+HÆ\u0003¢\u0006\u0002\u0010QJ2\u0010p\u001a&\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`-HÆ\u0003¢\u0006\u0002\u0010NJ.\u0010q\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`0HÆ\u0003¢\u0006\u0002\u0010NJ.\u0010r\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`2HÆ\u0003¢\u0006\u0002\u0010NJ,\u0010s\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`4HÆ\u0003¢\u0006\u0002\u0010NJ,\u0010t\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`6HÆ\u0003¢\u0006\u0002\u0010NJC\u0010u\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`8HÆ\u0003¢\u0006\u0002\u0010QJI\u0010v\u001a=\b\u0001\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`:HÆ\u0003¢\u0006\u0002\u0010QJ,\u0010w\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`<HÆ\u0003¢\u0006\u0002\u0010NJA\u0010x\u001a5\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(>\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`?HÆ\u0003¢\u0006\u0002\u0010QJA\u0010y\u001a5\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`AHÆ\u0003¢\u0006\u0002\u0010QJC\u0010z\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`CHÆ\u0003¢\u0006\u0002\u0010QJG\u0010{\u001a;\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`FHÆ\u0003¢\u0006\u0002\u0010QJA\u0010|\u001a5\b\u0001\u0012\u0013\u0012\u00110H¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b( \u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`JHÆ\u0003¢\u0006\u0002\u0010QJË\t\u0010}\u001a\u00020\u00002&\b\u0002\u0010\u0002\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u00062=\b\u0002\u0010\u0007\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u000e2;\b\u0002\u0010\u000f\u001a5\b\u0001\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u00132I\b\u0002\u0010\u0014\u001aC\b\u0001\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u00182,\b\u0002\u0010\u0019\u001a&\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u001a2(\b\u0002\u0010\u001b\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u001d2C\b\u0002\u0010\u001e\u001a=\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\u001f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b( \u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\"2;\b\u0002\u0010#\u001a5\b\u0001\u0012\u0013\u0012\u00110$¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`&2;\b\u0002\u0010'\u001a5\b\u0001\u0012\u0013\u0012\u00110(¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b()\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`+2,\b\u0002\u0010,\u001a&\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`-2(\b\u0002\u0010.\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`02(\b\u0002\u00101\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`22&\b\u0002\u00103\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`42&\b\u0002\u00105\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`62=\b\u0002\u00107\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`82C\b\u0002\u00109\u001a=\b\u0001\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`:2&\b\u0002\u0010;\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`<2;\b\u0002\u0010=\u001a5\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(>\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`?2;\b\u0002\u0010@\u001a5\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`A2=\b\u0002\u0010B\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`C2A\b\u0002\u0010D\u001a;\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`F2;\b\u0002\u0010G\u001a5\b\u0001\u0012\u0013\u0012\u00110H¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b( \u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`JHÆ\u0001¢\u0006\u0002\u0010~J\u0014\u0010\u007f\u001a\u00020\u00052\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u0081\u0001\u001a\u00030\u0082\u0001HÖ\u0001J\n\u0010\u0083\u0001\u001a\u00020\tHÖ\u0001R1\u0010\u0002\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006¢\u0006\n\n\u0002\u0010O\u001a\u0004\bM\u0010NRH\u0010\u0007\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u000e¢\u0006\n\n\u0002\u0010R\u001a\u0004\bP\u0010QRF\u0010\u000f\u001a5\b\u0001\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u0013¢\u0006\n\n\u0002\u0010R\u001a\u0004\bS\u0010QRT\u0010\u0014\u001aC\b\u0001\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\u0018¢\u0006\n\n\u0002\u0010R\u001a\u0004\bT\u0010QR7\u0010\u0019\u001a&\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u001a¢\u0006\n\n\u0002\u0010O\u001a\u0004\bU\u0010NR3\u0010\u001b\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u001d¢\u0006\n\n\u0002\u0010O\u001a\u0004\bV\u0010NRN\u0010\u001e\u001a=\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\u001f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b( \u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`\"¢\u0006\n\n\u0002\u0010R\u001a\u0004\bW\u0010QRF\u0010#\u001a5\b\u0001\u0012\u0013\u0012\u00110$¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`&¢\u0006\n\n\u0002\u0010R\u001a\u0004\bX\u0010QRF\u0010'\u001a5\b\u0001\u0012\u0013\u0012\u00110(¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b()\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`+¢\u0006\n\n\u0002\u0010R\u001a\u0004\bY\u0010QR7\u0010,\u001a&\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`-¢\u0006\n\n\u0002\u0010O\u001a\u0004\bZ\u0010NR3\u0010.\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`0¢\u0006\n\n\u0002\u0010O\u001a\u0004\b[\u0010NR3\u00101\u001a\"\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`2¢\u0006\n\n\u0002\u0010O\u001a\u0004\b\\\u0010NR1\u00103\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`4¢\u0006\n\n\u0002\u0010O\u001a\u0004\b]\u0010NR<\u00105\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`68\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010O\u0012\u0004\b^\u0010_\u001a\u0004\b`\u0010NRH\u00107\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`8¢\u0006\n\n\u0002\u0010R\u001a\u0004\ba\u0010QRN\u00109\u001a=\b\u0001\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`:¢\u0006\n\n\u0002\u0010R\u001a\u0004\bb\u0010QR1\u0010;\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`<¢\u0006\n\n\u0002\u0010O\u001a\u0004\b;\u0010NRF\u0010=\u001a5\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(>\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`?¢\u0006\n\n\u0002\u0010R\u001a\u0004\b=\u0010QRF\u0010@\u001a5\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`A¢\u0006\n\n\u0002\u0010R\u001a\u0004\b@\u0010QRH\u0010B\u001a7\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`C¢\u0006\n\n\u0002\u0010R\u001a\u0004\bc\u0010QRL\u0010D\u001a;\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u00150\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`F¢\u0006\n\n\u0002\u0010R\u001a\u0004\bd\u0010QRQ\u0010G\u001a5\b\u0001\u0012\u0013\u0012\u00110H¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b( \u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0004\u0018\u0001`J8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010R\u0012\u0004\be\u0010_\u001a\u0004\bf\u0010Q¨\u0006\u0084\u0001"}, d2 = {"Ldev/hyo/openiap/QueryHandlers;", "", "canPresentExternalPurchaseNoticeIOS", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Ldev/hyo/openiap/QueryCanPresentExternalPurchaseNoticeIOSHandler;", "currentEntitlementIOS", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "sku", "Ldev/hyo/openiap/PurchaseIOS;", "Ldev/hyo/openiap/QueryCurrentEntitlementIOSHandler;", "fetchProducts", "Ldev/hyo/openiap/ProductRequest;", "params", "Ldev/hyo/openiap/FetchProductsResult;", "Ldev/hyo/openiap/QueryFetchProductsHandler;", "getActiveSubscriptions", "", "subscriptionIds", "Ldev/hyo/openiap/ActiveSubscription;", "Ldev/hyo/openiap/QueryGetActiveSubscriptionsHandler;", "getAllTransactionsIOS", "Ldev/hyo/openiap/QueryGetAllTransactionsIOSHandler;", "getAppTransactionIOS", "Ldev/hyo/openiap/AppTransaction;", "Ldev/hyo/openiap/QueryGetAppTransactionIOSHandler;", "getAvailablePurchases", "Ldev/hyo/openiap/PurchaseOptions;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Ldev/hyo/openiap/Purchase;", "Ldev/hyo/openiap/QueryGetAvailablePurchasesHandler;", "getBillingChoiceInfoAndroid", "Ldev/hyo/openiap/GetBillingChoiceInfoParamsAndroid;", "Ldev/hyo/openiap/BillingChoiceInfoAndroid;", "Ldev/hyo/openiap/QueryGetBillingChoiceInfoAndroidHandler;", "getExternalPurchaseCustomLinkTokenIOS", "Ldev/hyo/openiap/ExternalPurchaseCustomLinkTokenTypeIOS;", "tokenType", "Ldev/hyo/openiap/ExternalPurchaseCustomLinkTokenResultIOS;", "Ldev/hyo/openiap/QueryGetExternalPurchaseCustomLinkTokenIOSHandler;", "getPendingTransactionsIOS", "Ldev/hyo/openiap/QueryGetPendingTransactionsIOSHandler;", "getPromotedProductIOS", "Ldev/hyo/openiap/ProductIOS;", "Ldev/hyo/openiap/QueryGetPromotedProductIOSHandler;", "getReceiptDataIOS", "Ldev/hyo/openiap/QueryGetReceiptDataIOSHandler;", "getStorefront", "Ldev/hyo/openiap/QueryGetStorefrontHandler;", "getStorefrontIOS", "Ldev/hyo/openiap/QueryGetStorefrontIOSHandler;", "getTransactionJwsIOS", "Ldev/hyo/openiap/QueryGetTransactionJwsIOSHandler;", "hasActiveSubscriptions", "Ldev/hyo/openiap/QueryHasActiveSubscriptionsHandler;", "isEligibleForExternalPurchaseCustomLinkIOS", "Ldev/hyo/openiap/QueryIsEligibleForExternalPurchaseCustomLinkIOSHandler;", "isEligibleForIntroOfferIOS", "groupID", "Ldev/hyo/openiap/QueryIsEligibleForIntroOfferIOSHandler;", "isTransactionVerifiedIOS", "Ldev/hyo/openiap/QueryIsTransactionVerifiedIOSHandler;", "latestTransactionIOS", "Ldev/hyo/openiap/QueryLatestTransactionIOSHandler;", "subscriptionStatusIOS", "Ldev/hyo/openiap/SubscriptionStatusIOS;", "Ldev/hyo/openiap/QuerySubscriptionStatusIOSHandler;", "validateReceiptIOS", "Ldev/hyo/openiap/VerifyPurchaseProps;", "Ldev/hyo/openiap/VerifyPurchaseResultIOS;", "Ldev/hyo/openiap/QueryValidateReceiptIOSHandler;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "getCanPresentExternalPurchaseNoticeIOS", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "getCurrentEntitlementIOS", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getFetchProducts", "getGetActiveSubscriptions", "getGetAllTransactionsIOS", "getGetAppTransactionIOS", "getGetAvailablePurchases", "getGetBillingChoiceInfoAndroid", "getGetExternalPurchaseCustomLinkTokenIOS", "getGetPendingTransactionsIOS", "getGetPromotedProductIOS", "getGetReceiptDataIOS", "getGetStorefront", "getGetStorefrontIOS$annotations", "()V", "getGetStorefrontIOS", "getGetTransactionJwsIOS", "getHasActiveSubscriptions", "getLatestTransactionIOS", "getSubscriptionStatusIOS", "getValidateReceiptIOS$annotations", "getValidateReceiptIOS", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Ldev/hyo/openiap/QueryHandlers;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class QueryHandlers {
    public static final int $stable = 8;
    private final Function1<Continuation<? super Boolean>, Object> canPresentExternalPurchaseNoticeIOS;
    private final Function2<String, Continuation<? super PurchaseIOS>, Object> currentEntitlementIOS;
    private final Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> fetchProducts;
    private final Function2<List<String>, Continuation<? super List<ActiveSubscription>>, Object> getActiveSubscriptions;
    private final Function1<Continuation<? super List<PurchaseIOS>>, Object> getAllTransactionsIOS;
    private final Function1<Continuation<? super AppTransaction>, Object> getAppTransactionIOS;
    private final Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> getAvailablePurchases;
    private final Function2<GetBillingChoiceInfoParamsAndroid, Continuation<? super BillingChoiceInfoAndroid>, Object> getBillingChoiceInfoAndroid;
    private final Function2<ExternalPurchaseCustomLinkTokenTypeIOS, Continuation<? super ExternalPurchaseCustomLinkTokenResultIOS>, Object> getExternalPurchaseCustomLinkTokenIOS;
    private final Function1<Continuation<? super List<PurchaseIOS>>, Object> getPendingTransactionsIOS;
    private final Function1<Continuation<? super ProductIOS>, Object> getPromotedProductIOS;
    private final Function1<Continuation<? super String>, Object> getReceiptDataIOS;
    private final Function1<Continuation<? super String>, Object> getStorefront;
    private final Function1<Continuation<? super String>, Object> getStorefrontIOS;
    private final Function2<String, Continuation<? super String>, Object> getTransactionJwsIOS;
    private final Function2<List<String>, Continuation<? super Boolean>, Object> hasActiveSubscriptions;
    private final Function1<Continuation<? super Boolean>, Object> isEligibleForExternalPurchaseCustomLinkIOS;
    private final Function2<String, Continuation<? super Boolean>, Object> isEligibleForIntroOfferIOS;
    private final Function2<String, Continuation<? super Boolean>, Object> isTransactionVerifiedIOS;
    private final Function2<String, Continuation<? super PurchaseIOS>, Object> latestTransactionIOS;
    private final Function2<String, Continuation<? super List<SubscriptionStatusIOS>>, Object> subscriptionStatusIOS;
    private final Function2<VerifyPurchaseProps, Continuation<? super VerifyPurchaseResultIOS>, Object> validateReceiptIOS;

    public QueryHandlers() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
    }

    @Deprecated(message = "Use getStorefront. Scheduled for removal in OpenIAP 3.0.")
    public static /* synthetic */ void getGetStorefrontIOS$annotations() {
    }

    @Deprecated(message = "Use verifyPurchase. Scheduled for removal in OpenIAP 3.0.")
    public static /* synthetic */ void getValidateReceiptIOS$annotations() {
    }

    public final Function1<Continuation<? super Boolean>, Object> component1() {
        return this.canPresentExternalPurchaseNoticeIOS;
    }

    public final Function1<Continuation<? super List<PurchaseIOS>>, Object> component10() {
        return this.getPendingTransactionsIOS;
    }

    public final Function1<Continuation<? super ProductIOS>, Object> component11() {
        return this.getPromotedProductIOS;
    }

    public final Function1<Continuation<? super String>, Object> component12() {
        return this.getReceiptDataIOS;
    }

    public final Function1<Continuation<? super String>, Object> component13() {
        return this.getStorefront;
    }

    public final Function1<Continuation<? super String>, Object> component14() {
        return this.getStorefrontIOS;
    }

    public final Function2<String, Continuation<? super String>, Object> component15() {
        return this.getTransactionJwsIOS;
    }

    public final Function2<List<String>, Continuation<? super Boolean>, Object> component16() {
        return this.hasActiveSubscriptions;
    }

    public final Function1<Continuation<? super Boolean>, Object> component17() {
        return this.isEligibleForExternalPurchaseCustomLinkIOS;
    }

    public final Function2<String, Continuation<? super Boolean>, Object> component18() {
        return this.isEligibleForIntroOfferIOS;
    }

    public final Function2<String, Continuation<? super Boolean>, Object> component19() {
        return this.isTransactionVerifiedIOS;
    }

    public final Function2<String, Continuation<? super PurchaseIOS>, Object> component2() {
        return this.currentEntitlementIOS;
    }

    public final Function2<String, Continuation<? super PurchaseIOS>, Object> component20() {
        return this.latestTransactionIOS;
    }

    public final Function2<String, Continuation<? super List<SubscriptionStatusIOS>>, Object> component21() {
        return this.subscriptionStatusIOS;
    }

    public final Function2<VerifyPurchaseProps, Continuation<? super VerifyPurchaseResultIOS>, Object> component22() {
        return this.validateReceiptIOS;
    }

    public final Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> component3() {
        return this.fetchProducts;
    }

    public final Function2<List<String>, Continuation<? super List<ActiveSubscription>>, Object> component4() {
        return this.getActiveSubscriptions;
    }

    public final Function1<Continuation<? super List<PurchaseIOS>>, Object> component5() {
        return this.getAllTransactionsIOS;
    }

    public final Function1<Continuation<? super AppTransaction>, Object> component6() {
        return this.getAppTransactionIOS;
    }

    public final Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> component7() {
        return this.getAvailablePurchases;
    }

    public final Function2<GetBillingChoiceInfoParamsAndroid, Continuation<? super BillingChoiceInfoAndroid>, Object> component8() {
        return this.getBillingChoiceInfoAndroid;
    }

    public final Function2<ExternalPurchaseCustomLinkTokenTypeIOS, Continuation<? super ExternalPurchaseCustomLinkTokenResultIOS>, Object> component9() {
        return this.getExternalPurchaseCustomLinkTokenIOS;
    }

    public final QueryHandlers copy(Function1<? super Continuation<? super Boolean>, ? extends Object> canPresentExternalPurchaseNoticeIOS, Function2<? super String, ? super Continuation<? super PurchaseIOS>, ? extends Object> currentEntitlementIOS, Function2<? super ProductRequest, ? super Continuation<? super FetchProductsResult>, ? extends Object> fetchProducts, Function2<? super List<String>, ? super Continuation<? super List<ActiveSubscription>>, ? extends Object> getActiveSubscriptions, Function1<? super Continuation<? super List<PurchaseIOS>>, ? extends Object> getAllTransactionsIOS, Function1<? super Continuation<? super AppTransaction>, ? extends Object> getAppTransactionIOS, Function2<? super PurchaseOptions, ? super Continuation<? super List<? extends Purchase>>, ? extends Object> getAvailablePurchases, Function2<? super GetBillingChoiceInfoParamsAndroid, ? super Continuation<? super BillingChoiceInfoAndroid>, ? extends Object> getBillingChoiceInfoAndroid, Function2<? super ExternalPurchaseCustomLinkTokenTypeIOS, ? super Continuation<? super ExternalPurchaseCustomLinkTokenResultIOS>, ? extends Object> getExternalPurchaseCustomLinkTokenIOS, Function1<? super Continuation<? super List<PurchaseIOS>>, ? extends Object> getPendingTransactionsIOS, Function1<? super Continuation<? super ProductIOS>, ? extends Object> getPromotedProductIOS, Function1<? super Continuation<? super String>, ? extends Object> getReceiptDataIOS, Function1<? super Continuation<? super String>, ? extends Object> getStorefront, Function1<? super Continuation<? super String>, ? extends Object> getStorefrontIOS, Function2<? super String, ? super Continuation<? super String>, ? extends Object> getTransactionJwsIOS, Function2<? super List<String>, ? super Continuation<? super Boolean>, ? extends Object> hasActiveSubscriptions, Function1<? super Continuation<? super Boolean>, ? extends Object> isEligibleForExternalPurchaseCustomLinkIOS, Function2<? super String, ? super Continuation<? super Boolean>, ? extends Object> isEligibleForIntroOfferIOS, Function2<? super String, ? super Continuation<? super Boolean>, ? extends Object> isTransactionVerifiedIOS, Function2<? super String, ? super Continuation<? super PurchaseIOS>, ? extends Object> latestTransactionIOS, Function2<? super String, ? super Continuation<? super List<SubscriptionStatusIOS>>, ? extends Object> subscriptionStatusIOS, Function2<? super VerifyPurchaseProps, ? super Continuation<? super VerifyPurchaseResultIOS>, ? extends Object> validateReceiptIOS) {
        return new QueryHandlers(canPresentExternalPurchaseNoticeIOS, currentEntitlementIOS, fetchProducts, getActiveSubscriptions, getAllTransactionsIOS, getAppTransactionIOS, getAvailablePurchases, getBillingChoiceInfoAndroid, getExternalPurchaseCustomLinkTokenIOS, getPendingTransactionsIOS, getPromotedProductIOS, getReceiptDataIOS, getStorefront, getStorefrontIOS, getTransactionJwsIOS, hasActiveSubscriptions, isEligibleForExternalPurchaseCustomLinkIOS, isEligibleForIntroOfferIOS, isTransactionVerifiedIOS, latestTransactionIOS, subscriptionStatusIOS, validateReceiptIOS);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryHandlers)) {
            return false;
        }
        QueryHandlers queryHandlers = (QueryHandlers) other;
        return Intrinsics.areEqual(this.canPresentExternalPurchaseNoticeIOS, queryHandlers.canPresentExternalPurchaseNoticeIOS) && Intrinsics.areEqual(this.currentEntitlementIOS, queryHandlers.currentEntitlementIOS) && Intrinsics.areEqual(this.fetchProducts, queryHandlers.fetchProducts) && Intrinsics.areEqual(this.getActiveSubscriptions, queryHandlers.getActiveSubscriptions) && Intrinsics.areEqual(this.getAllTransactionsIOS, queryHandlers.getAllTransactionsIOS) && Intrinsics.areEqual(this.getAppTransactionIOS, queryHandlers.getAppTransactionIOS) && Intrinsics.areEqual(this.getAvailablePurchases, queryHandlers.getAvailablePurchases) && Intrinsics.areEqual(this.getBillingChoiceInfoAndroid, queryHandlers.getBillingChoiceInfoAndroid) && Intrinsics.areEqual(this.getExternalPurchaseCustomLinkTokenIOS, queryHandlers.getExternalPurchaseCustomLinkTokenIOS) && Intrinsics.areEqual(this.getPendingTransactionsIOS, queryHandlers.getPendingTransactionsIOS) && Intrinsics.areEqual(this.getPromotedProductIOS, queryHandlers.getPromotedProductIOS) && Intrinsics.areEqual(this.getReceiptDataIOS, queryHandlers.getReceiptDataIOS) && Intrinsics.areEqual(this.getStorefront, queryHandlers.getStorefront) && Intrinsics.areEqual(this.getStorefrontIOS, queryHandlers.getStorefrontIOS) && Intrinsics.areEqual(this.getTransactionJwsIOS, queryHandlers.getTransactionJwsIOS) && Intrinsics.areEqual(this.hasActiveSubscriptions, queryHandlers.hasActiveSubscriptions) && Intrinsics.areEqual(this.isEligibleForExternalPurchaseCustomLinkIOS, queryHandlers.isEligibleForExternalPurchaseCustomLinkIOS) && Intrinsics.areEqual(this.isEligibleForIntroOfferIOS, queryHandlers.isEligibleForIntroOfferIOS) && Intrinsics.areEqual(this.isTransactionVerifiedIOS, queryHandlers.isTransactionVerifiedIOS) && Intrinsics.areEqual(this.latestTransactionIOS, queryHandlers.latestTransactionIOS) && Intrinsics.areEqual(this.subscriptionStatusIOS, queryHandlers.subscriptionStatusIOS) && Intrinsics.areEqual(this.validateReceiptIOS, queryHandlers.validateReceiptIOS);
    }

    public int hashCode() {
        Function1<Continuation<? super Boolean>, Object> function1 = this.canPresentExternalPurchaseNoticeIOS;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function2<String, Continuation<? super PurchaseIOS>, Object> function2 = this.currentEntitlementIOS;
        int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> function3 = this.fetchProducts;
        int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function2<List<String>, Continuation<? super List<ActiveSubscription>>, Object> function4 = this.getActiveSubscriptions;
        int iHashCode4 = (iHashCode3 + (function4 == null ? 0 : function4.hashCode())) * 31;
        Function1<Continuation<? super List<PurchaseIOS>>, Object> function5 = this.getAllTransactionsIOS;
        int iHashCode5 = (iHashCode4 + (function5 == null ? 0 : function5.hashCode())) * 31;
        Function1<Continuation<? super AppTransaction>, Object> function6 = this.getAppTransactionIOS;
        int iHashCode6 = (iHashCode5 + (function6 == null ? 0 : function6.hashCode())) * 31;
        Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> function7 = this.getAvailablePurchases;
        int iHashCode7 = (iHashCode6 + (function7 == null ? 0 : function7.hashCode())) * 31;
        Function2<GetBillingChoiceInfoParamsAndroid, Continuation<? super BillingChoiceInfoAndroid>, Object> function8 = this.getBillingChoiceInfoAndroid;
        int iHashCode8 = (iHashCode7 + (function8 == null ? 0 : function8.hashCode())) * 31;
        Function2<ExternalPurchaseCustomLinkTokenTypeIOS, Continuation<? super ExternalPurchaseCustomLinkTokenResultIOS>, Object> function9 = this.getExternalPurchaseCustomLinkTokenIOS;
        int iHashCode9 = (iHashCode8 + (function9 == null ? 0 : function9.hashCode())) * 31;
        Function1<Continuation<? super List<PurchaseIOS>>, Object> function10 = this.getPendingTransactionsIOS;
        int iHashCode10 = (iHashCode9 + (function10 == null ? 0 : function10.hashCode())) * 31;
        Function1<Continuation<? super ProductIOS>, Object> function11 = this.getPromotedProductIOS;
        int iHashCode11 = (iHashCode10 + (function11 == null ? 0 : function11.hashCode())) * 31;
        Function1<Continuation<? super String>, Object> function12 = this.getReceiptDataIOS;
        int iHashCode12 = (iHashCode11 + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<Continuation<? super String>, Object> function13 = this.getStorefront;
        int iHashCode13 = (iHashCode12 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function1<Continuation<? super String>, Object> function14 = this.getStorefrontIOS;
        int iHashCode14 = (iHashCode13 + (function14 == null ? 0 : function14.hashCode())) * 31;
        Function2<String, Continuation<? super String>, Object> function15 = this.getTransactionJwsIOS;
        int iHashCode15 = (iHashCode14 + (function15 == null ? 0 : function15.hashCode())) * 31;
        Function2<List<String>, Continuation<? super Boolean>, Object> function16 = this.hasActiveSubscriptions;
        int iHashCode16 = (iHashCode15 + (function16 == null ? 0 : function16.hashCode())) * 31;
        Function1<Continuation<? super Boolean>, Object> function17 = this.isEligibleForExternalPurchaseCustomLinkIOS;
        int iHashCode17 = (iHashCode16 + (function17 == null ? 0 : function17.hashCode())) * 31;
        Function2<String, Continuation<? super Boolean>, Object> function18 = this.isEligibleForIntroOfferIOS;
        int iHashCode18 = (iHashCode17 + (function18 == null ? 0 : function18.hashCode())) * 31;
        Function2<String, Continuation<? super Boolean>, Object> function19 = this.isTransactionVerifiedIOS;
        int iHashCode19 = (iHashCode18 + (function19 == null ? 0 : function19.hashCode())) * 31;
        Function2<String, Continuation<? super PurchaseIOS>, Object> function20 = this.latestTransactionIOS;
        int iHashCode20 = (iHashCode19 + (function20 == null ? 0 : function20.hashCode())) * 31;
        Function2<String, Continuation<? super List<SubscriptionStatusIOS>>, Object> function21 = this.subscriptionStatusIOS;
        int iHashCode21 = (iHashCode20 + (function21 == null ? 0 : function21.hashCode())) * 31;
        Function2<VerifyPurchaseProps, Continuation<? super VerifyPurchaseResultIOS>, Object> function22 = this.validateReceiptIOS;
        return iHashCode21 + (function22 != null ? function22.hashCode() : 0);
    }

    public String toString() {
        return "QueryHandlers(canPresentExternalPurchaseNoticeIOS=" + this.canPresentExternalPurchaseNoticeIOS + ", currentEntitlementIOS=" + this.currentEntitlementIOS + ", fetchProducts=" + this.fetchProducts + ", getActiveSubscriptions=" + this.getActiveSubscriptions + ", getAllTransactionsIOS=" + this.getAllTransactionsIOS + ", getAppTransactionIOS=" + this.getAppTransactionIOS + ", getAvailablePurchases=" + this.getAvailablePurchases + ", getBillingChoiceInfoAndroid=" + this.getBillingChoiceInfoAndroid + ", getExternalPurchaseCustomLinkTokenIOS=" + this.getExternalPurchaseCustomLinkTokenIOS + ", getPendingTransactionsIOS=" + this.getPendingTransactionsIOS + ", getPromotedProductIOS=" + this.getPromotedProductIOS + ", getReceiptDataIOS=" + this.getReceiptDataIOS + ", getStorefront=" + this.getStorefront + ", getStorefrontIOS=" + this.getStorefrontIOS + ", getTransactionJwsIOS=" + this.getTransactionJwsIOS + ", hasActiveSubscriptions=" + this.hasActiveSubscriptions + ", isEligibleForExternalPurchaseCustomLinkIOS=" + this.isEligibleForExternalPurchaseCustomLinkIOS + ", isEligibleForIntroOfferIOS=" + this.isEligibleForIntroOfferIOS + ", isTransactionVerifiedIOS=" + this.isTransactionVerifiedIOS + ", latestTransactionIOS=" + this.latestTransactionIOS + ", subscriptionStatusIOS=" + this.subscriptionStatusIOS + ", validateReceiptIOS=" + this.validateReceiptIOS + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QueryHandlers(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function2<? super String, ? super Continuation<? super PurchaseIOS>, ? extends Object> function2, Function2<? super ProductRequest, ? super Continuation<? super FetchProductsResult>, ? extends Object> function3, Function2<? super List<String>, ? super Continuation<? super List<ActiveSubscription>>, ? extends Object> function4, Function1<? super Continuation<? super List<PurchaseIOS>>, ? extends Object> function5, Function1<? super Continuation<? super AppTransaction>, ? extends Object> function6, Function2<? super PurchaseOptions, ? super Continuation<? super List<? extends Purchase>>, ? extends Object> function7, Function2<? super GetBillingChoiceInfoParamsAndroid, ? super Continuation<? super BillingChoiceInfoAndroid>, ? extends Object> function8, Function2<? super ExternalPurchaseCustomLinkTokenTypeIOS, ? super Continuation<? super ExternalPurchaseCustomLinkTokenResultIOS>, ? extends Object> function9, Function1<? super Continuation<? super List<PurchaseIOS>>, ? extends Object> function10, Function1<? super Continuation<? super ProductIOS>, ? extends Object> function11, Function1<? super Continuation<? super String>, ? extends Object> function12, Function1<? super Continuation<? super String>, ? extends Object> function13, Function1<? super Continuation<? super String>, ? extends Object> function14, Function2<? super String, ? super Continuation<? super String>, ? extends Object> function15, Function2<? super List<String>, ? super Continuation<? super Boolean>, ? extends Object> function16, Function1<? super Continuation<? super Boolean>, ? extends Object> function17, Function2<? super String, ? super Continuation<? super Boolean>, ? extends Object> function18, Function2<? super String, ? super Continuation<? super Boolean>, ? extends Object> function19, Function2<? super String, ? super Continuation<? super PurchaseIOS>, ? extends Object> function20, Function2<? super String, ? super Continuation<? super List<SubscriptionStatusIOS>>, ? extends Object> function21, Function2<? super VerifyPurchaseProps, ? super Continuation<? super VerifyPurchaseResultIOS>, ? extends Object> function22) {
        this.canPresentExternalPurchaseNoticeIOS = function1;
        this.currentEntitlementIOS = function2;
        this.fetchProducts = function3;
        this.getActiveSubscriptions = function4;
        this.getAllTransactionsIOS = function5;
        this.getAppTransactionIOS = function6;
        this.getAvailablePurchases = function7;
        this.getBillingChoiceInfoAndroid = function8;
        this.getExternalPurchaseCustomLinkTokenIOS = function9;
        this.getPendingTransactionsIOS = function10;
        this.getPromotedProductIOS = function11;
        this.getReceiptDataIOS = function12;
        this.getStorefront = function13;
        this.getStorefrontIOS = function14;
        this.getTransactionJwsIOS = function15;
        this.hasActiveSubscriptions = function16;
        this.isEligibleForExternalPurchaseCustomLinkIOS = function17;
        this.isEligibleForIntroOfferIOS = function18;
        this.isTransactionVerifiedIOS = function19;
        this.latestTransactionIOS = function20;
        this.subscriptionStatusIOS = function21;
        this.validateReceiptIOS = function22;
    }

    public /* synthetic */ QueryHandlers(Function1 function1, Function2 function2, Function2 function3, Function2 function4, Function1 function5, Function1 function6, Function2 function7, Function2 function8, Function2 function9, Function1 function10, Function1 function11, Function1 function12, Function1 function13, Function1 function14, Function2 function15, Function2 function16, Function1 function17, Function2 function18, Function2 function19, Function2 function20, Function2 function21, Function2 function22, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1, (i & 2) != 0 ? null : function2, (i & 4) != 0 ? null : function3, (i & 8) != 0 ? null : function4, (i & 16) != 0 ? null : function5, (i & 32) != 0 ? null : function6, (i & 64) != 0 ? null : function7, (i & 128) != 0 ? null : function8, (i & 256) != 0 ? null : function9, (i & 512) != 0 ? null : function10, (i & 1024) != 0 ? null : function11, (i & 2048) != 0 ? null : function12, (i & 4096) != 0 ? null : function13, (i & 8192) != 0 ? null : function14, (i & 16384) != 0 ? null : function15, (i & 32768) != 0 ? null : function16, (i & 65536) != 0 ? null : function17, (i & 131072) != 0 ? null : function18, (i & 262144) != 0 ? null : function19, (i & 524288) != 0 ? null : function20, (i & 1048576) != 0 ? null : function21, (i & 2097152) != 0 ? null : function22);
    }

    public final Function1<Continuation<? super Boolean>, Object> getCanPresentExternalPurchaseNoticeIOS() {
        return this.canPresentExternalPurchaseNoticeIOS;
    }

    public final Function2<String, Continuation<? super PurchaseIOS>, Object> getCurrentEntitlementIOS() {
        return this.currentEntitlementIOS;
    }

    public final Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> getFetchProducts() {
        return this.fetchProducts;
    }

    public final Function2<List<String>, Continuation<? super List<ActiveSubscription>>, Object> getGetActiveSubscriptions() {
        return this.getActiveSubscriptions;
    }

    public final Function1<Continuation<? super List<PurchaseIOS>>, Object> getGetAllTransactionsIOS() {
        return this.getAllTransactionsIOS;
    }

    public final Function1<Continuation<? super AppTransaction>, Object> getGetAppTransactionIOS() {
        return this.getAppTransactionIOS;
    }

    public final Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> getGetAvailablePurchases() {
        return this.getAvailablePurchases;
    }

    public final Function2<GetBillingChoiceInfoParamsAndroid, Continuation<? super BillingChoiceInfoAndroid>, Object> getGetBillingChoiceInfoAndroid() {
        return this.getBillingChoiceInfoAndroid;
    }

    public final Function2<ExternalPurchaseCustomLinkTokenTypeIOS, Continuation<? super ExternalPurchaseCustomLinkTokenResultIOS>, Object> getGetExternalPurchaseCustomLinkTokenIOS() {
        return this.getExternalPurchaseCustomLinkTokenIOS;
    }

    public final Function1<Continuation<? super List<PurchaseIOS>>, Object> getGetPendingTransactionsIOS() {
        return this.getPendingTransactionsIOS;
    }

    public final Function1<Continuation<? super ProductIOS>, Object> getGetPromotedProductIOS() {
        return this.getPromotedProductIOS;
    }

    public final Function1<Continuation<? super String>, Object> getGetReceiptDataIOS() {
        return this.getReceiptDataIOS;
    }

    public final Function1<Continuation<? super String>, Object> getGetStorefront() {
        return this.getStorefront;
    }

    public final Function1<Continuation<? super String>, Object> getGetStorefrontIOS() {
        return this.getStorefrontIOS;
    }

    public final Function2<String, Continuation<? super String>, Object> getGetTransactionJwsIOS() {
        return this.getTransactionJwsIOS;
    }

    public final Function2<List<String>, Continuation<? super Boolean>, Object> getHasActiveSubscriptions() {
        return this.hasActiveSubscriptions;
    }

    public final Function1<Continuation<? super Boolean>, Object> isEligibleForExternalPurchaseCustomLinkIOS() {
        return this.isEligibleForExternalPurchaseCustomLinkIOS;
    }

    public final Function2<String, Continuation<? super Boolean>, Object> isEligibleForIntroOfferIOS() {
        return this.isEligibleForIntroOfferIOS;
    }

    public final Function2<String, Continuation<? super Boolean>, Object> isTransactionVerifiedIOS() {
        return this.isTransactionVerifiedIOS;
    }

    public final Function2<String, Continuation<? super PurchaseIOS>, Object> getLatestTransactionIOS() {
        return this.latestTransactionIOS;
    }

    public final Function2<String, Continuation<? super List<SubscriptionStatusIOS>>, Object> getSubscriptionStatusIOS() {
        return this.subscriptionStatusIOS;
    }

    public final Function2<VerifyPurchaseProps, Continuation<? super VerifyPurchaseResultIOS>, Object> getValidateReceiptIOS() {
        return this.validateReceiptIOS;
    }
}
