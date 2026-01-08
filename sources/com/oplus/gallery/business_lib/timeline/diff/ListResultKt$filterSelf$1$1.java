package com.oplus.gallery.business_lib.timeline.diff;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.znb;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ListResult.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "invoke"}, k = 3, mv = {1, 9, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nListResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListResult.kt\ncom/oplus/gallery/business_lib/timeline/diff/ListResultKt$filterSelf$1$1\n*L\n1#1,84:1\n*E\n"})
/* loaded from: classes8.dex */
public final class ListResultKt$filterSelf$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<Object, Boolean> $predicate;
    final /* synthetic */ znb<Object> $this_apply;
    final /* synthetic */ Iterable<Object> $this_filterSelf;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ListResultKt$filterSelf$1$1(Iterable<Object> iterable, Function1<Object, Boolean> function1, znb<Object> znb) {
        super(0);
        this.$this_filterSelf = iterable;
        this.$predicate = function1;
        this.$this_apply = znb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Iterator<Object> it = this.$this_filterSelf.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (this.$predicate.invoke(next).booleanValue()) {
                Function1<? super Object, Unit> function1 = this.$this_apply.c;
                if (function1 != null) {
                    function1.invoke(next);
                }
            } else {
                it.remove();
                Function1<? super Object, Unit> function12 = this.$this_apply.b;
                if (function12 != null) {
                    function12.invoke(next);
                }
            }
        }
    }
}
