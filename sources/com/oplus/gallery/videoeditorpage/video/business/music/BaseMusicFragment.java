package com.oplus.gallery.videoeditorpage.video.business.music;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.oplus.aiunit.vision.bpe;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.rpa;
import com.oplus.gallery.foundation.ui.BaseUiFragment;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;

/* loaded from: classes11.dex */
public class BaseMusicFragment extends BaseUiFragment implements rpa {
    public ch6 f;
    public b<BaseMusicItem> g;
    public Activity j;
    public int e = -1;
    public String h = "";
    public String i = "";

    /* loaded from: classes11.dex */
    public class a extends bpe {
        public a(Fragment fragment) {
            super(fragment);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(@NonNull WindowInsetsCompat windowInsetsCompat, boolean z) {
            int i;
            BaseMusicFragment baseMusicFragment = BaseMusicFragment.this;
            View view = baseMusicFragment.getView();
            if (view != null) {
                if (baseMusicFragment.requireActivity().isInMultiWindowMode()) {
                    if (baseMusicFragment.e == -1) {
                        baseMusicFragment.e = view.getPaddingBottom();
                    }
                    int paddingLeft = view.getPaddingLeft();
                    int paddingTop = view.getPaddingTop();
                    int paddingRight = view.getPaddingRight();
                    Context applicationContext = baseMusicFragment.requireContext().getApplicationContext();
                    int identifier = applicationContext.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                    if (identifier > 0) {
                        i = applicationContext.getResources().getDimensionPixelSize(identifier);
                    } else {
                        i = 0;
                    }
                    view.setPadding(paddingLeft, paddingTop, paddingRight, baseMusicFragment.getResources().getDimensionPixelSize(R$dimen.videoeditor_music_list_fragment_bottom_margin) + i);
                    return;
                }
                int paddingLeft2 = view.getPaddingLeft();
                int paddingTop2 = view.getPaddingTop();
                int paddingRight2 = view.getPaddingRight();
                int i2 = baseMusicFragment.e;
                if (i2 == -1) {
                    i2 = view.getPaddingBottom();
                }
                view.setPadding(paddingLeft2, paddingTop2, paddingRight2, i2);
                baseMusicFragment.e = -1;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void L(long j, boolean z) {
        kg8.G(3, "BaseMusicFragment", "[onPlaybackDelayed] delayTimeInMs: " + j + ", isVideo = " + z);
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void d1(long j, long j2, boolean z) {
        StringBuilder sb = new StringBuilder("[onPlaybackStart] isSuccess: ");
        sb.append(z);
        sb.append(", startPosition: ");
        sb.append(j);
        kg8.w("BaseMusicFragment", 3, lp6.b(sb, ", endPosition: ", j2));
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof Activity) {
            this.j = (Activity) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ch6 ch6 = this.f;
        if (ch6 != null) {
            ch6.T(this);
        }
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void onHardwareError(int i, @NonNull String str) {
        kg8.l("BaseMusicFragment", 3, dl2.a("[onHardwareError] errorType: ", i, ", stringInfo = ", str), null);
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void u1(int i, @NonNull String str) {
        kg8.l("BaseMusicFragment", 3, dl2.a("[onPlaybackException] exceptionType: ", i, ", exceptionString = ", str), null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Activity activity) {
        super.onAttach(activity);
        this.j = activity;
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void U() {
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void p() {
    }

    /* loaded from: classes11.dex */
    public interface b<T> {
        default void m(int i, String str, BaseMusicItem baseMusicItem) {
            R(baseMusicItem, str, i);
        }

        default void n0(@NonNull BaseMusicItem baseMusicItem) {
        }

        default void o0(String str) {
        }

        default void R(BaseMusicItem baseMusicItem, String str, int i) {
        }
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void Q0(long j) {
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void s0(long j) {
    }
}
