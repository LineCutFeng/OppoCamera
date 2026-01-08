package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.os.Bundle;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class ha2 extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ Ref.IntRef $imageCount;
    final /* synthetic */ int $labelId;
    final /* synthetic */ Resources $resource;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ Ref.IntRef $videoCount;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Ref.IntRef $imageCount;
        final /* synthetic */ int $labelId;
        final /* synthetic */ Resources $resource;
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ Ref.IntRef $videoCount;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.ha2$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0231a extends Lambda implements Function1<Integer, Unit> {
            final /* synthetic */ Ref.IntRef $imageCount;
            final /* synthetic */ int $labelId;
            final /* synthetic */ Set<fue> $set;
            final /* synthetic */ TrackCallerEntry $trackCallerEntry;
            final /* synthetic */ Ref.IntRef $videoCount;
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0231a(TrackCallerEntry trackCallerEntry, Ref.IntRef intRef, Ref.IntRef intRef2, BottomMenuHelper bottomMenuHelper, Set<fue> set, int i) {
                super(1);
                this.$trackCallerEntry = trackCallerEntry;
                this.$imageCount = intRef;
                this.$videoCount = intRef2;
                this.this$0 = bottomMenuHelper;
                this.$set = set;
                this.$labelId = i;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                String albumsActionCurrentPage = this.$trackCallerEntry.getAlbumsActionCurrentPage();
                String valueOf = String.valueOf(this.$imageCount.element);
                fn0.g(null, null, "26", this.$trackCallerEntry.getCurrentAlbumName(), this.$trackCallerEntry.getPath(), albumsActionCurrentPage, String.valueOf(this.$videoCount.element), valueOf, null, Integer.valueOf(i == -3 ? 1 : 2), null, 6663);
                if (i == -3) {
                    BottomMenuHelper bottomMenuHelper = this.this$0;
                    List list = CollectionsKt.toList(this.$set);
                    int i2 = this.$labelId;
                    TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    bottomMenuHelper.V(i2, trackCallerEntry, list, ra2.INSTANCE);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, Ref.IntRef intRef2, Resources resources, BottomMenuHelper bottomMenuHelper, TrackCallerEntry trackCallerEntry, Set<fue> set, int i) {
            super(1);
            this.$imageCount = intRef;
            this.$videoCount = intRef2;
            this.$resource = resources;
            this.this$0 = bottomMenuHelper;
            this.$trackCallerEntry = trackCallerEntry;
            this.$set = set;
            this.$labelId = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            String quantityString;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.$imageCount.element = bundle.getInt("key_image_count", 0);
            this.$videoCount.element = bundle.getInt("key_video_count", 0);
            String string = this.$resource.getString(R$string.base_side_pane_remove);
            int i = this.$imageCount.element;
            if (i == 0) {
                Resources resources = this.$resource;
                int i2 = R$plurals.base_characters_move_selection_video;
                int i3 = this.$videoCount.element;
                quantityString = resources.getQuantityString(i2, i3, Integer.valueOf(i3));
            } else {
                int i4 = this.$videoCount.element;
                if (i4 == 0) {
                    quantityString = this.$resource.getQuantityString(R$plurals.base_characters_merge_selection_photo, i, Integer.valueOf(i));
                } else {
                    int i5 = i + i4;
                    quantityString = this.$resource.getQuantityString(R$plurals.base_characters_move_selection_project, i5, Integer.valueOf(i5));
                }
            }
            BottomMenuHelper bottomMenuHelper = this.this$0;
            Intrinsics.checkNotNull(string);
            BottomMenuHelper.a0(bottomMenuHelper, string, null, quantityString, "action_not_this_label", new C0231a(this.$trackCallerEntry, this.$imageCount, this.$videoCount, this.this$0, this.$set, this.$labelId), 10);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ha2(BottomMenuHelper bottomMenuHelper, Ref.IntRef intRef, Ref.IntRef intRef2, Resources resources, TrackCallerEntry trackCallerEntry, int i) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$imageCount = intRef;
        this.$videoCount = intRef2;
        this.$resource = resources;
        this.$trackCallerEntry = trackCallerEntry;
        this.$labelId = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<fue> set) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(set, "set");
        WeakReference<nrj> weakReference = this.this$0.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.getSelectedItemImageAndVideoCount(new a(this.$imageCount, this.$videoCount, this.$resource, this.this$0, this.$trackCallerEntry, set, this.$labelId));
        }
    }
}
