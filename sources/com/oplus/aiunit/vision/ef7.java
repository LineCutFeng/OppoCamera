package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.viewholder.MusicItemViewHolder;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExpandableViewHolder.kt */
/* loaded from: classes11.dex */
public final class ef7 {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView f3657a;
    public final ArrayList<Integer> b = new ArrayList<>();
    public final Lazy c = LazyKt.lazy(new b(this));
    public int d = -1;

    /* compiled from: ExpandableViewHolder.kt */
    /* loaded from: classes11.dex */
    public final class a<VH extends RecyclerView.ViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        public int f3658a = -1;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }
    }

    /* compiled from: ExpandableViewHolder.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<a<MusicItemViewHolder>> {
        final /* synthetic */ ef7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ef7 ef7) {
            super(0);
            this.this$0 = ef7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a<MusicItemViewHolder> invoke() {
            return new a<>();
        }
    }

    public ef7(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f3657a = recyclerView;
    }

    public static final void a(ef7 ef7, MusicItemViewHolder musicItemViewHolder, RelativeLayout relativeLayout, boolean z) {
        musicItemViewHolder.d.h.setSelected(false);
        musicItemViewHolder.G(false);
        if (musicItemViewHolder.j.isDownloaded()) {
            musicItemViewHolder.H(false);
        }
        relativeLayout.setVisibility(8);
        if (z) {
            ValueAnimator a2 = gmn.a(musicItemViewHolder);
            relativeLayout.setVisibility(0);
            if (a2 != null) {
                a2.addListener(new ff7(relativeLayout));
            }
            if (a2 != null) {
                a2.start();
            }
        }
    }

    public static final void b(ef7 ef7, MusicItemViewHolder musicItemViewHolder, RelativeLayout relativeLayout, boolean z) {
        musicItemViewHolder.d.h.setSelected(true);
        musicItemViewHolder.G(true);
        relativeLayout.setVisibility(0);
        if (z) {
            ValueAnimator a2 = gmn.a(musicItemViewHolder);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(a2);
            animatorSet.setDuration(300L);
            animatorSet.start();
        }
    }
}
