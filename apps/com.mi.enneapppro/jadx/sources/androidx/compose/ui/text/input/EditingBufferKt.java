package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", "target", "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m2544updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM2380getLengthimpl;
        int iM2382getMinimpl = TextRange.m2382getMinimpl(j);
        int iM2381getMaximpl = TextRange.m2381getMaximpl(j);
        if (TextRange.m2386intersects5zctL8(j2, j)) {
            if (TextRange.m2374contains5zctL8(j2, j)) {
                iM2382getMinimpl = TextRange.m2382getMinimpl(j2);
                iM2381getMaximpl = iM2382getMinimpl;
            } else {
                if (TextRange.m2374contains5zctL8(j, j2)) {
                    iM2380getLengthimpl = TextRange.m2380getLengthimpl(j2);
                } else if (TextRange.m2375containsimpl(j2, iM2382getMinimpl)) {
                    iM2382getMinimpl = TextRange.m2382getMinimpl(j2);
                    iM2380getLengthimpl = TextRange.m2380getLengthimpl(j2);
                } else {
                    iM2381getMaximpl = TextRange.m2382getMinimpl(j2);
                }
                iM2381getMaximpl -= iM2380getLengthimpl;
            }
        } else if (iM2381getMaximpl > TextRange.m2382getMinimpl(j2)) {
            iM2382getMinimpl -= TextRange.m2380getLengthimpl(j2);
            iM2380getLengthimpl = TextRange.m2380getLengthimpl(j2);
            iM2381getMaximpl -= iM2380getLengthimpl;
        }
        return TextRangeKt.TextRange(iM2382getMinimpl, iM2381getMaximpl);
    }
}
