package com.oplus.gallery.searchpage;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.transition.TransitionSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleKt;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.aij;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.b31;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bvm;
import com.oplus.aiunit.vision.c2b;
import com.oplus.aiunit.vision.ckj;
import com.oplus.aiunit.vision.cl8;
import com.oplus.aiunit.vision.cmn;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.el8;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.fij;
import com.oplus.aiunit.vision.fk8;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gij;
import com.oplus.aiunit.vision.gyl;
import com.oplus.aiunit.vision.h64;
import com.oplus.aiunit.vision.hw8;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jao;
import com.oplus.aiunit.vision.jyl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kh;
import com.oplus.aiunit.vision.kt8;
import com.oplus.aiunit.vision.lij;
import com.oplus.aiunit.vision.m7a;
import com.oplus.aiunit.vision.mmj;
import com.oplus.aiunit.vision.nl7;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.ogl;
import com.oplus.aiunit.vision.ot8;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pa7;
import com.oplus.aiunit.vision.pbb;
import com.oplus.aiunit.vision.pij;
import com.oplus.aiunit.vision.pmj;
import com.oplus.aiunit.vision.qmj;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.qt8;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tb5;
import com.oplus.aiunit.vision.tij;
import com.oplus.aiunit.vision.tkj;
import com.oplus.aiunit.vision.tt;
import com.oplus.aiunit.vision.umj;
import com.oplus.aiunit.vision.v1l;
import com.oplus.aiunit.vision.vri;
import com.oplus.aiunit.vision.vsc;
import com.oplus.aiunit.vision.vw;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wjb;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.xjb;
import com.oplus.aiunit.vision.xkj;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y7l;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yka;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.z1l;
import com.oplus.aiunit.vision.z7j;
import com.oplus.aiunit.vision.zgb;
import com.oplus.aiunit.vision.zjb;
import com.oplus.aiunit.vision.zjj;
import com.oplus.aiunit.vision.zr2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchRecommendFragment;
import com.oplus.gallery.searchpage.SearchResultFragment;
import com.oplus.gallery.searchpage.animate.TextResizeTransition;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;
import com.oplus.gallery.searchpage.ui.SearchView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.support.snackbar.R$drawable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

@w6j
/* loaded from: classes10.dex */
public class SearchActivity extends BasePermissionsActivity implements tij, SearchView.i, GallerySearchLayout.a, SearchView.j, TextView.OnEditorActionListener, SearchRecommendFragment.c, View.OnLayoutChangeListener, SearchView.h, TemplateFragment.a {
    public static final int[] o0;
    public COUIToolbar Q;
    public int Y;
    public ViewGroup c0;
    public TextView d0;
    public final Handler C = new Handler();
    public final iwh D = tb5.f10271a.c(8, getClass().getSimpleName());
    public ViewGroup E = null;
    public RelativeLayout F = null;
    public View G = null;
    public View H = null;
    public GallerySearchLayout O = null;
    public SearchView P = null;
    public SearchRecommendFragment R = null;
    public SearchResultFragment S = null;
    public c T = null;
    public long U = 0;
    public boolean V = false;
    public int W = 0;
    public boolean X = false;
    public boolean Z = false;
    public boolean a0 = false;
    public boolean b0 = false;
    public boolean e0 = false;
    public final c f0 = new c();
    public HandlerThread g0 = null;
    public b h0 = null;
    public String i0 = TrackHelper.VALUE_SOURCE_QQ_0;
    public boolean j0 = false;
    public String k0 = "";
    public boolean l0 = false;
    public ActivityResultLauncher<Intent> m0 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.kij
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            ActivityResult activityResult = (ActivityResult) obj;
            int[] iArr = SearchActivity.o0;
            SearchActivity searchActivity = SearchActivity.this;
            searchActivity.getClass();
            if (activityResult != null && activityResult.getResultCode() == -1 && !TextUtils.isEmpty(searchActivity.k0)) {
                searchActivity.x0(searchActivity.k0);
            }
        }
    });
    public final lij n0 = new lij(this);

    /* loaded from: classes10.dex */
    public interface a {
    }

    /* loaded from: classes10.dex */
    public static class b extends y7l<SearchActivity> {
        public b(SearchActivity searchActivity, Looper looper) {
            super(searchActivity, looper);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.os.Message, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.y7l
        public final void a(Message message, SearchActivity searchActivity) {
            yka yka;
            SearchActivity searchActivity2 = searchActivity;
            int i = message.what;
            if (i == 1) {
                c cVar = searchActivity2.T;
                et4.a(searchActivity2, qt8.a(), true, cVar);
                et4.a(searchActivity2, ot8.a(), true, cVar);
                et4.a(searchActivity2, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, cVar);
                et4.a(searchActivity2, amj.m, true, cVar);
                et4.a(searchActivity2, amj.j, true, cVar);
                et4.a(searchActivity2, amj.l, false, cVar);
                et4.a(searchActivity2, amj.n, false, cVar);
                et4.a(searchActivity2, kt8.a(), false, cVar);
                kg8.e("SearchActivity", "registerContentObserverImpl", null);
            } else if (i == 2) {
                et4.b(searchActivity2, searchActivity2.T);
                kg8.e("SearchActivity", "unregisterContentObserverImpl", null);
            } else if (i == 3) {
                int[] iArr = SearchActivity.o0;
                BuildersKt.launch(LifecycleKt.getCoroutineScope(searchActivity2.getLifecycle()), Dispatchers.getIO(), CoroutineStart.DEFAULT, new aij());
                String editTextString = searchActivity2.P.getEditTextString();
                String[] strArr = searchActivity2.S.i0;
                if (strArr == null || strArr.length == 0) {
                    if (!SearchActivity.z0()) {
                        ArrayList<CharSequence> c = zjj.c(editTextString);
                        String a2 = zjj.a(c);
                        kg8.e("SearchActivity", "refreshResult onChange query = " + a2 + ", newKeywords = " + c + ", getKeywords = " + zjj.b() + ", getKeywordText = " + zjj.a(c), null);
                        editTextString = a2;
                    }
                    SearchResultFragment searchResultFragment = searchActivity2.S;
                    searchResultFragment.U2(editTextString, 0, false, false, -1, searchResultFragment.A0);
                } else {
                    zr2.e(yxh.a("refreshResult onChange query = ", editTextString, "; keywords[0] : "), strArr[0], "SearchActivity", null);
                    searchActivity2.S.V2(editTextString, strArr, 0);
                }
                kg8.F("SearchActivity", String.format("[onChange] Trigger re-update suggestion result with \"%s\"", editTextString));
            } else if (i == 4 && (yka = (yka) ((GalleryApplication) zt4.f13129a).a(yka.class)) != null) {
                yka.H0(amj.g);
                yfa.b(yka);
            }
        }
    }

    /* loaded from: classes10.dex */
    public static class c extends dn9 {
        public static final /* synthetic */ int c = 0;
        public final WeakReference<SearchActivity> b;

        public c(SearchActivity searchActivity) {
            super(null);
            this.b = new WeakReference<>(searchActivity);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            SearchActivity searchActivity = this.b.get();
            if (searchActivity != null && !searchActivity.isDestroyed() && !searchActivity.isFinishing()) {
                searchActivity.runOnUiThread(new vri(3, searchActivity, uri));
            }
        }
    }

    /* loaded from: classes10.dex */
    public static class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<GallerySearchLayout> f15341a;

        public d(GallerySearchLayout gallerySearchLayout) {
            this.f15341a = new WeakReference<>(gallerySearchLayout);
        }

        @Override // java.lang.Runnable
        public final void run() {
            GallerySearchLayout gallerySearchLayout;
            kg8.c("SearchActivity", 3, new fk8(1));
            WeakReference<GallerySearchLayout> weakReference = this.f15341a;
            if (weakReference != null && (gallerySearchLayout = weakReference.get()) != null) {
                gallerySearchLayout.a(1);
            }
        }
    }

    static {
        int i = R$anim.common_fade_in;
        int i2 = R$anim.common_fade_out;
        o0 = new int[]{i, i2, i, i2};
    }

    public static boolean z0() {
        return bq4.d("feature_is_support_andes_search", false, false);
    }

    public final void A0() {
        SearchRecommendFragment searchRecommendFragment;
        if (this.a0 && (searchRecommendFragment = this.R) != null && !this.f0.f15364a) {
            searchRecommendFragment.H2();
        }
    }

    public final void B0() {
        if (Math.abs(System.currentTimeMillis() - this.U) >= 500) {
            GallerySearchLayout gallerySearchLayout = this.O;
            if (gallerySearchLayout != null) {
                gallerySearchLayout.b(false);
            }
            this.P.clearFocus();
        }
    }

    public final void C0(String str) {
        String trim;
        m7a m7a;
        String str2;
        boolean z;
        if (!z0()) {
            trim = zjj.a(zjj.c(str));
        } else {
            trim = str.trim();
            if (!this.l0 && (m7a = (m7a) ((GalleryApplication) getApplicationContext()).a(m7a.class)) != null) {
                m7a.w2("is_execute_andes_search", true);
                m7a.close();
                kg8.c("SearchActivity", 3, new zgb(1));
            }
        }
        if (!this.b0 || !trim.isEmpty()) {
            String trim2 = trim.trim();
            int i = 8;
            if (trim.isEmpty()) {
                SearchResultFragment.a aVar = this.S.D0;
                if (aVar != null) {
                    aVar.obtainMessage(3).sendToTarget();
                }
                TextView textView = this.d0;
                if (str.isEmpty()) {
                    i = 0;
                }
                textView.setVisibility(i);
            } else if (jyl.b(trim) || trim2.isEmpty()) {
                if (trim2.isEmpty()) {
                    this.d0.setVisibility(0);
                    str2 = trim;
                } else {
                    this.d0.setVisibility(8);
                    str2 = "emoji";
                }
                umj.c("2006004001", new pmj(str2, String.valueOf(0), this.i0, umj.f10885a));
                this.S.g0 = trim;
                E0(1);
            } else {
                this.d0.setVisibility(8);
                kg8.c("SearchActivity", 3, new xjb(1));
                SearchResultFragment searchResultFragment = this.S;
                searchResultFragment.U2(trim, this.W, true, false, -1, searchResultFragment.A0);
                SearchResultFragment searchResultFragment2 = this.S;
                searchResultFragment2.getClass();
                if (!SearchResultFragment.L2() || searchResultFragment2.B0 == null) {
                    kg8.c("SearchResultFragment", 3, new h64(1));
                } else {
                    if (str == null || str.equals(searchResultFragment2.h0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        kg8.c("SearchResultFragment", 3, new xkj());
                    } else if (str.equals(searchResultFragment2.G)) {
                        kg8.c("SearchResultFragment", 3, new vsc(1));
                    } else if (str.equals(searchResultFragment2.g0)) {
                        searchResultFragment2.D0.post(new jao(searchResultFragment2, str));
                        searchResultFragment2.G = null;
                    }
                }
            }
        } else {
            this.b0 = false;
            SearchView searchView = this.P;
            searchView.o(false);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f15382a;
            searchAutoComplete.requestFocus();
            SearchView.SearchAutoComplete.a(searchAutoComplete, true);
            A0();
            SearchResultFragment.a aVar2 = this.S.D0;
            if (aVar2 != null) {
                aVar2.obtainMessage(3).sendToTarget();
            }
            this.d0.setVisibility(0);
        }
        this.W = 0;
    }

    public final void D0(int i, String str, pbb pbb) {
        String str2;
        boolean z;
        if (this.V) {
            kg8.B("SearchActivity", "[onRecommendClicked] type:" + i + ", recommend:" + str + ", canceled because the last one wasn't finished yet");
            return;
        }
        kg8.B("SearchActivity", "[onRecommendClicked] type:" + i + ", recommend:" + str);
        SearchRecommendFragment searchRecommendFragment = this.R;
        int i2 = 0;
        if (searchRecommendFragment != null) {
            Deferred<Object> deferred = searchRecommendFragment.R;
            if (deferred == null || deferred.isCompleted() || searchRecommendFragment.R.isCancelled()) {
                searchRecommendFragment.R = ew4.a(LifecycleKt.getCoroutineScope(searchRecommendFragment.getLifecycle()), Dispatchers.getIO(), CoroutineStart.DEFAULT, new SearchRecommendFragment.d(i, str, pbb, this), null);
                z = true;
            } else {
                z = false;
            }
            this.V = z;
        }
        umj.c("2006004001", new mmj(str, umj.f10885a));
        if (i == 128) {
            SearchView searchView = this.P;
            if (searchView != null) {
                str2 = searchView.getEditTextString();
            } else {
                str2 = "";
            }
            Intrinsics.checkNotNullParameter(str, "word");
            int a2 = umj.a(str);
            if (a2 == 3) {
                i2 = 1;
            } else if (a2 == 4) {
                i2 = 2;
            } else if (a2 == 6) {
                i2 = 3;
            } else if (a2 == 7) {
                i2 = 4;
            } else if (a2 == 9) {
                i2 = 5;
            }
            umj.c("2006004007", new qmj(str2, umj.f10885a, str, i2));
        }
    }

    public final void E0(int i) {
        sum.a("onSearchResultChanged status = ", i, "SearchActivity", null);
        if (i == 1) {
            SearchRecommendFragment searchRecommendFragment = this.R;
            if (searchRecommendFragment != null) {
                searchRecommendFragment.J2(false);
            }
            SearchResultFragment searchResultFragment = this.S;
            if (searchResultFragment != null) {
                searchResultFragment.R2(0, false, false, this.P.C);
            }
        } else if (i == 2) {
            SearchRecommendFragment searchRecommendFragment2 = this.R;
            if (searchRecommendFragment2 != null) {
                searchRecommendFragment2.J2(false);
            }
            SearchResultFragment searchResultFragment2 = this.S;
            if (searchResultFragment2 != null) {
                searchResultFragment2.R2(8, true, false, this.P.C);
                if (this.X && this.S.K2()) {
                    this.X = false;
                    SearchResultFragment.a aVar = this.S.D0;
                    if (aVar != null) {
                        aVar.obtainMessage(4).sendToTarget();
                    }
                }
            }
        } else if (i == 3) {
            SearchRecommendFragment searchRecommendFragment3 = this.R;
            if (searchRecommendFragment3 != null) {
                searchRecommendFragment3.J2(false);
            }
            SearchResultFragment searchResultFragment3 = this.S;
            if (searchResultFragment3 != null) {
                searchResultFragment3.R2(0, false, true, this.P.C);
            }
        } else if (i == 4) {
            SearchRecommendFragment searchRecommendFragment4 = this.R;
            if (searchRecommendFragment4 != null) {
                searchRecommendFragment4.J2(true);
            }
            SearchResultFragment searchResultFragment4 = this.S;
            if (searchResultFragment4 != null) {
                searchResultFragment4.R2(8, false, false, this.P.C);
            }
        }
        this.Y = i;
    }

    public final void F0(String str) {
        kg8.d("SearchActivity", "saveHistoricalSuggestion query = " + str);
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, getResources().getString(R$string.base_back_title_with_no_name))) {
            BuildersKt.launch(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(str) { // from class: com.oplus.aiunit.vision.jij

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f5912a;

                {
                    this.f5912a = r1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    int[] iArr = SearchActivity.o0;
                    x2b.a aVar = new x2b.a();
                    aVar.f6623a = 0;
                    aVar.b = 18;
                    aVar.f = new d2j(this.f5912a, 1);
                    aVar.a().a();
                    return null;
                }
            });
        }
    }

    public final void G0(Bundle bundle, String str) {
        h0(R$id.base_fragment_container, str, bundle, this, o0);
        this.C.post(new b31(this, 10));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void L0() {
        setSupportActionBar(this.Q);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        int i;
        if (this.F != null) {
            int B = B(true);
            Insets d2 = qol.d(windowInsetsCompat, true);
            if (W()) {
                i = d2.bottom;
            } else {
                i = 0;
            }
            this.E.setPadding(d2.left, B, d2.right, i);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(@NonNull AppUiResponder.b bVar) {
        super.a(bVar);
        boolean z = !ogj.k(this);
        kg8.d("SearchActivity", "onAppUiStateChanged isSmallScreenWhenInit:" + this.j0 + "  isCurrentSmallScreen:" + z);
        if (this.j0 != z) {
            ViewGroup viewGroup = this.c0;
            if (viewGroup != null) {
                viewGroup.setTransitionName("invalid_transition");
            }
            TextView textView = this.d0;
            if (textView != null) {
                textView.setTransitionName("invalid_transition");
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0049, code lost:
        if (r8.getY() < ((float) r5)) goto L_0x004b;
     */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r8) {
        /*
            r7 = this;
            int r0 = r8.getAction()
            if (r0 != 0) goto L_0x0055
            android.view.View r0 = r7.getCurrentFocus()
            r1 = 0
            if (r0 == 0) goto L_0x004b
            boolean r2 = r0 instanceof android.widget.EditText
            if (r2 == 0) goto L_0x004b
            int[] r2 = new int[]{r1, r1}
            r0.getLocationInWindow(r2)
            r3 = r2[r1]
            r4 = 1
            r2 = r2[r4]
            int r5 = r0.getHeight()
            int r5 = r5 + r2
            int r0 = r0.getWidth()
            int r0 = r0 + r3
            float r6 = r8.getX()
            float r3 = (float) r3
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x004c
            float r3 = r8.getX()
            float r0 = (float) r0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x004c
            float r0 = r8.getY()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x004c
            float r0 = r8.getY()
            float r2 = (float) r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x004c
        L_0x004b:
            r4 = r1
        L_0x004c:
            if (r4 == 0) goto L_0x0055
            com.oplus.gallery.searchpage.ui.GallerySearchLayout r0 = r7.O
            if (r0 == 0) goto L_0x0055
            r0.b(r1)
        L_0x0055:
            boolean r7 = super.dispatchTouchEvent(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.SearchActivity.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void f1(boolean z) {
        this.Q.setIsTitleCenterStyle(false);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void h(boolean z) {
        if (z) {
            this.Q.setIsTitleCenterStyle(false);
            this.O.setVisibility(8);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeAsUpIndicator(R$drawable.coui_menu_ic_cancel);
            getSupportActionBar().setHomeActionContentDescription(R$string.base_close);
        } else {
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            this.Q.setIsTitleCenterStyle(false);
            this.O.setVisibility(0);
            this.Q.setTitle("");
        }
        invalidateOptionsMenu();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, android.database.ContentObserver] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ce A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #0 {all -> 0x00e4, blocks: (B:23:0x0084, B:25:0x008c, B:27:0x0092, B:29:0x009a, B:31:0x00a0, B:33:0x00a9, B:36:0x00b3, B:38:0x00bb, B:43:0x00c6, B:45:0x00ce, B:48:0x00d7, B:50:0x00de), top: B:65:0x0084 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d5  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o0(boolean r12) {
        /*
        // Method dump skipped, instructions count: 307
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.SearchActivity.o0(boolean):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ArrayList<CharSequence> charSequenceArrayListExtra;
        super.onActivityResult(i, i2, intent);
        StringBuilder a2 = bl2.a("onActivityResult requestCode = ", i, ", resultCode = ", i2, ", getKeywords = ");
        a2.append(zjj.b());
        a2.append(", getTextSize = ");
        a2.append(this.P.getSearchAutoComplete().getTextSize());
        kg8.e("SearchActivity", a2.toString(), null);
        if (i2 != 133) {
            switch (i2) {
                case 201:
                    Intent intent2 = p7b.f8370a;
                    if (intent != null) {
                        try {
                            charSequenceArrayListExtra = intent.getCharSequenceArrayListExtra("search_keywords");
                        } catch (Exception e) {
                            kg8.o("IntentUtils", "getCharSequenceArrayListExtra, catch error. key = search_keywords, e=", e);
                        }
                        if (charSequenceArrayListExtra != null || charSequenceArrayListExtra.isEmpty()) {
                            this.P.getSearchAutoComplete().getText().clear();
                            E0(4);
                            this.P.b();
                            return;
                        }
                        zjj.f(charSequenceArrayListExtra);
                        String a3 = zjj.a(charSequenceArrayListExtra);
                        this.P.getSearchAutoComplete().setText(a3);
                        this.P.a(charSequenceArrayListExtra);
                        E0(2);
                        C0(zjj.a(charSequenceArrayListExtra));
                        kg8.e("SearchActivity", "onActivityResult.RESULT_BLANK keywords = " + charSequenceArrayListExtra + ", newText = " + ((Object) a3) + ", getKeywordText = " + zjj.a(charSequenceArrayListExtra) + ", getTextSize = " + this.P.getSearchAutoComplete().getTextSize(), null);
                        return;
                    }
                    charSequenceArrayListExtra = null;
                    if (charSequenceArrayListExtra != null) {
                    }
                    this.P.getSearchAutoComplete().getText().clear();
                    E0(4);
                    this.P.b();
                    return;
                case 202:
                    E0(4);
                    synchronized (zjj.class) {
                        zjj.f13028a.clear();
                    }
                    this.P.b();
                    return;
                case EventType.SCENE_MODE_AUDIO_IN:
                    finish();
                    return;
                default:
                    return;
            }
        } else if (z7j.d(this)) {
            kg8.c("SearchActivity", 3, new el8(1));
            getContentResolver().notifyChange(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null);
            hw8.d(this);
            onResume();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onBackPressed() {
        this.E.setVisibility(0);
        if (j() > 2) {
            if (M()) {
                b0();
                if (j() == 2) {
                    if (this.Y == 4) {
                        this.P.b();
                    } else {
                        SearchView searchView = this.P;
                        searchView.j(searchView.getQuery(), false);
                    }
                    A0();
                }
                L0();
            }
        } else if (this.b0) {
            if (this.P.getEditTextString().isEmpty()) {
                C0("");
            } else {
                this.P.b();
            }
        } else if (this.Y == 4) {
            if (this.e0) {
                q(false);
            }
            GallerySearchLayout gallerySearchLayout = this.O;
            if (gallerySearchLayout != null) {
                gallerySearchLayout.a(0);
                this.O.d();
                this.P.j("", false);
            }
            supportFinishAfterTransition();
        } else {
            E0(2);
            if (this.P.getEditTextString().isEmpty()) {
                C0("");
            } else {
                this.P.b();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.oplus.gallery.searchpage.ui.GallerySearchLayout.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onClickCancel() {
        /*
            r3 = this;
            java.lang.String r0 = com.oplus.aiunit.vision.umj.f10885a
            com.oplus.aiunit.vision.imj r1 = new com.oplus.aiunit.vision.imj
            r1.<init>(r0)
            java.lang.String r0 = "2006004001"
            com.oplus.aiunit.vision.umj.c(r0, r1)
            com.oplus.gallery.searchpage.ui.GallerySearchLayout r0 = r3.O
            r1 = 0
            if (r0 == 0) goto L_0x001e
            r0.b(r1)
            com.oplus.gallery.searchpage.ui.GallerySearchLayout r0 = r3.O
            r0.a(r1)
            com.oplus.gallery.searchpage.ui.GallerySearchLayout r0 = r3.O
            r0.d()
        L_0x001e:
            com.oplus.gallery.searchpage.ui.SearchView r0 = r3.P
            com.oplus.gallery.searchpage.ui.SearchView$SearchAutoComplete r0 = r0.f15382a
            if (r0 != 0) goto L_0x002c
            java.lang.String r0 = "SearchView"
            java.lang.String r2 = "hasInputWord--mSearchSrcTextView is null "
            com.oplus.aiunit.vision.kg8.n(r0, r2)
            goto L_0x003a
        L_0x002c:
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L_0x003a
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x003a
            r0 = 1
            goto L_0x003b
        L_0x003a:
            r0 = r1
        L_0x003b:
            if (r0 != 0) goto L_0x0045
            com.oplus.gallery.searchpage.ui.SearchView r0 = r3.P
            boolean r0 = r0.f()
            if (r0 == 0) goto L_0x004d
        L_0x0045:
            com.oplus.aiunit.vision.sij r0 = new com.oplus.aiunit.vision.sij
            r0.<init>()
            r3.setEnterSharedElementCallback(r0)
        L_0x004d:
            boolean r0 = r3.e0
            if (r0 == 0) goto L_0x0054
            r3.q(r1)
        L_0x0054:
            com.oplus.gallery.searchpage.SearchResultFragment r0 = r3.S
            if (r0 == 0) goto L_0x005b
            r0.T2()
        L_0x005b:
            r3.supportFinishAfterTransition()
            java.util.ArrayList<java.lang.CharSequence> r3 = com.oplus.aiunit.vision.zjj.f13028a
            java.lang.Class<com.oplus.aiunit.vision.zjj> r3 = com.oplus.aiunit.vision.zjj.class
            monitor-enter(r3)
            java.util.ArrayList<java.lang.CharSequence> r0 = com.oplus.aiunit.vision.zjj.f13028a     // Catch: all -> 0x006a
            r0.clear()     // Catch: all -> 0x006a
            monitor-exit(r3)
            return
        L_0x006a:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.SearchActivity.onClickCancel():void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"ScreencaptureDetector"})
    public final void onCreate(Bundle bundle) {
        boolean z;
        fh2.b.b(0, this);
        super.onCreate(bundle);
        umj.f10885a = tt.b(this);
        BuildersKt.launch(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getIO(), CoroutineStart.DEFAULT, new aij());
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        setContentView(R$layout.search_activity_layout);
        Intent intent = getIntent();
        if (intent != null) {
            this.e0 = intent.getBooleanExtra("key_statusbar_tint", false);
            this.i0 = intent.getStringExtra("jump_source");
        }
        this.E = (ViewGroup) findViewById(R$id.search_container);
        this.F = (RelativeLayout) findViewById(R$id.rl_search_top_bar);
        this.H = findViewById(R$id.search_content_view);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String name = SearchRecommendFragment.class.getName();
        if (supportFragmentManager.findFragmentByTag(name) == null && o(name) != null) {
            p(1, true, name, true);
        }
        this.R = (SearchRecommendFragment) i58.c(supportFragmentManager, null, R$id.fragment_search_recommend, SearchRecommendFragment.class, name, null, null, this, true, new int[]{0, 0, 0, 0}, 0);
        String name2 = SearchResultFragment.class.getName();
        if (supportFragmentManager.findFragmentByTag(name2) == null && o(name2) != null) {
            p(1, true, name2, true);
        }
        SearchResultFragment searchResultFragment = (SearchResultFragment) i58.c(supportFragmentManager, null, R$id.fragment_search_results, SearchResultFragment.class, name2, null, null, this, true, new int[]{0, 0, 0, 0}, 0);
        this.S = searchResultFragment;
        SearchRecommendFragment searchRecommendFragment = this.R;
        if (searchRecommendFragment != null) {
            searchRecommendFragment.D = this;
        }
        if (searchResultFragment != null) {
            searchResultFragment.F = this;
        }
        this.H.addOnLayoutChangeListener(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar);
        this.Q = cOUIToolbar;
        Menu menu = cOUIToolbar.getMenu();
        if (menu != null) {
            menu.clear();
        }
        setSupportActionBar(this.Q);
        COUIToolbar cOUIToolbar2 = this.Q;
        if (cOUIToolbar2 != null) {
            cOUIToolbar2.addOnLayoutChangeListener(this.n0);
        }
        View inflate = getLayoutInflater().inflate(R$layout.search_bar_layout, (ViewGroup) new LinearLayout(this), false);
        this.G = inflate;
        GallerySearchLayout gallerySearchLayout = (GallerySearchLayout) inflate.findViewById(R$id.search_header);
        this.O = gallerySearchLayout;
        this.c0 = (ViewGroup) gallerySearchLayout.findViewById(R$id.search_background_layout);
        this.d0 = (TextView) this.O.findViewById(R$id.tv_input_animate);
        this.P = this.O.getSearchView();
        GallerySearchLayout gallerySearchLayout2 = this.O;
        if (gallerySearchLayout2.g == null) {
            gallerySearchLayout2.g = new ArrayList();
        }
        gallerySearchLayout2.g.add(this);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.Q.setSearchView(this.G);
        this.Q.setUseResponsivePadding(false);
        this.P.setQueryHint("");
        this.P.setSaveEnabled(true);
        this.P.setOnQueryTextListener(this);
        this.P.setOnSearchViewClickListener(this);
        this.P.setImeOptions(33554435);
        this.P.getSearchAutoComplete().setOnEditorActionListener(this);
        this.P.setOnWordDeleteListener(new b(this));
        jyl.a(this.P.getSearchAutoComplete(), new gyl(50, getString(R$string.common_input_exceed_limit), true));
        SearchView searchView = this.P;
        if (searchView != null) {
            searchView.postDelayed(new d(this.O), 450);
        }
        y0();
        E0(4);
        this.T = new c(this);
        r0();
        HandlerThread handlerThread = new HandlerThread("SearchResultReloadObserver");
        this.g0 = handlerThread;
        handlerThread.start();
        b bVar = new b(this, this.g0.getLooper());
        this.h0 = bVar;
        bVar.sendEmptyMessage(1);
        this.f0.b = new a(this);
        WeakReference<Activity> weakReference = this.l;
        rkb.f9520a.getClass();
        rkb.c("search_page", weakReference);
        Transition inflateTransition = TransitionInflater.from(this).inflateTransition(R$transition.search_enter_fade_in_transition);
        Transition inflateTransition2 = TransitionInflater.from(this).inflateTransition(R$transition.search_enter_fade_out_transition);
        getWindow().setEnterTransition(inflateTransition);
        getWindow().setReturnTransition(inflateTransition2);
        if (k().i.f14056a.booleanValue() || ResourceUtils.e(this)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new TextResizeTransition());
            transitionSet.addTransition(new cmn());
            transitionSet.addTarget((View) this.d0);
            transitionSet.addTarget((View) this.c0);
            transitionSet.setDuration(450L);
            transitionSet.setInterpolator((TimeInterpolator) new COUIMoveEaseInterpolator());
            getWindow().setSharedElementEnterTransition(transitionSet);
            getWindow().setSharedElementExitTransition(transitionSet);
            this.d0.setTransitionName("input_text_transition");
            this.c0.setTransitionName("search_transition");
            setEnterSharedElementCallback(new bvm(getIntent(), this.d0, this.c0));
            this.O.c(false);
        } else {
            this.O.c(true);
        }
        this.j0 = !ogj.k(this);
        m7a m7a = (m7a) ((GalleryApplication) getApplicationContext()).a(m7a.class);
        if (m7a != null) {
            this.l0 = Boolean.TRUE.equals(m7a.l6("is_execute_andes_search", false));
            m7a.close();
            kg8.c("SearchActivity", 3, new Function0() { // from class: com.oplus.aiunit.vision.oij
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int[] iArr = SearchActivity.o0;
                    return "loadAndesSearchState, mAndesSearchState = " + SearchActivity.this.l0;
                }
            });
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        fh2.b.c(this);
        ActivityResultLauncher<Intent> activityResultLauncher = this.m0;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
            this.m0 = null;
        }
        COUIToolbar cOUIToolbar = this.Q;
        if (cOUIToolbar != null) {
            cOUIToolbar.removeOnLayoutChangeListener(this.n0);
        }
        b bVar = this.h0;
        if (bVar != null) {
            bVar.sendEmptyMessage(2);
        } else {
            et4.b(this, this.T);
            kg8.K("SearchActivity", "unregisterContentObserver with mResultRefreshHandler is null", null);
        }
        r0();
        if (z0()) {
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.nij
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    int[] iArr = SearchActivity.o0;
                    SearchActivity searchActivity = SearchActivity.this;
                    searchActivity.getClass();
                    kg8.b("SearchActivity", 3, "release multi modal and text embedding ability");
                    n5a n5a = (zfa) ((GalleryApplication) searchActivity.getApplicationContext()).a(zfa.class);
                    try {
                        uda uda = (uda) ((GalleryApplication) searchActivity.getApplicationContext()).a(uda.class);
                        n5a = (n5a) ((GalleryApplication) searchActivity.getApplicationContext()).a(n5a.class);
                        if (uda != null) {
                            try {
                                uda.release();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (n5a != null) {
                            n5a.release();
                        }
                        if (n5a != null) {
                            n5a.release();
                        }
                        if (n5a != null) {
                            n5a.close();
                        }
                        if (uda != null) {
                            uda.close();
                        }
                        if (n5a == null) {
                            return null;
                        }
                        n5a.close();
                        return null;
                    } finally {
                        if (n5a != null) {
                            try {
                                n5a.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                    }
                }
            });
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0122  */
    @Override // android.widget.TextView.OnEditorActionListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onEditorAction(android.widget.TextView r11, int r12, android.view.KeyEvent r13) {
        /*
        // Method dump skipped, instructions count: 296
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.SearchActivity.onEditorAction(android.widget.TextView, int, android.view.KeyEvent):boolean");
    }

    @ogl(supportSticky = false, threadType = 1)
    public void onEnterGallery(pa7 pa7) {
        kg8.c("SearchActivity", 3, new pij(pa7, 0));
        if (z0()) {
            BuildersKt.launch(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.qij
                /* JADX WARNING: Code restructure failed: missing block: B:30:0x009b, code lost:
                    if (r3 != false) goto L_0x013e;
                 */
                @Override // kotlin.jvm.functions.Function2
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
                    /*
                    // Method dump skipped, instructions count: 343
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qij.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        kg8.c("SearchActivity", 3, new cl8(1));
        setIntent(intent);
        this.C.post(new c2b(this, 4));
        y0();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem == null) {
            return false;
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        kg8.c("SearchActivity", 3, new zjb(1));
        if (!this.X) {
            E0(this.Y);
        }
        A0();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        kg8.c("SearchActivity", 3, new wjb(2));
        b bVar = this.h0;
        if (bVar != null) {
            bVar.sendEmptyMessage(4);
        }
    }

    public final void r0() {
        b bVar = this.h0;
        if (bVar != null) {
            bVar.removeMessages(3);
            this.h0.removeMessages(1);
            this.h0 = null;
        }
        if (this.g0 != null) {
            kg8.e("SearchActivity", "destroyHandlerThread quitSafely", null);
            this.g0.quitSafely();
        }
    }

    public final void s0() {
        vw vwVar = new vw();
        vwVar.b = true;
        vwVar.c = new kh(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_picture_caption_dialog_download_title, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_picture_caption_dialog_update_des, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_picture_caption_dialog_content, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_picture_caption_dialog_download_fail, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_picture_caption_dialog_install_fail, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_picture_caption_dialog_update, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_picture_caption_dialog_downloading, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_picture_caption_dialog_update_finish, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_picture_caption_dialog_download_finish);
        vwVar.a(this, new fij(), new gij());
    }

    @Override // android.app.Activity, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.Q.setTitle(charSequence);
    }

    public final void t0(int i, String str, String str2) {
        u0(i, str, str2, getString(R$string.model_search_recommend_recently_added).equals(str));
    }

    public final void u0(int i, String str, String str2, boolean z) {
        boolean z2;
        fue c2 = t1l.c1.c(str2.hashCode());
        tkj tkj = (tkj) j45.h(c2);
        if (tkj == null) {
            kg8.o("SearchActivity", "goToAlbumPage error, album is null, path = " + c2, null);
            return;
        }
        if (i == 8 || i == 128) {
            z2 = true;
        } else {
            z2 = false;
        }
        tkj.d0(new tkj.a(str2, zjj.b(), i, z, false));
        Bundle bundle = new Bundle();
        bundle.putString("media-path", c2.toString());
        bundle.putString("gallery-id-list", str2);
        bundle.putString("album_title", str);
        bundle.putBoolean("hide_internal_toolbar", false);
        bundle.putBoolean("from_search_activity", true);
        if (z2) {
            bundle.putBoolean("need_scroll_to_bottom", false);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("is_positive_order", false);
            bundle.putBundle("albumModelBundle.key", bundle2);
        }
        G0(bundle, "router://main/album_fragment");
    }

    public final void v0(String str, String str2, String str3) {
        fue c2 = t1l.d1.c(str2.hashCode());
        ckj ckj = (ckj) j45.h(c2);
        if (ckj == null) {
            kg8.n("SearchActivity", "goToMultiModalResultPage error, album is null, path = " + c2);
            return;
        }
        ckj.d0(new nl7.a(str3));
        Bundle bundle = new Bundle();
        bundle.putString("media-path", c2.toString());
        bundle.putString("gallery-id-list", str2);
        bundle.putString("album_title", str);
        bundle.putBoolean("hide_internal_toolbar", false);
        bundle.putBoolean("from_search_activity", true);
        G0(bundle, "router://main/album_fragment");
    }

    public final void w0(long j, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("media-path", v1l.d.d(j).toString());
        bundle.putString("album_title", str);
        bundle.putBoolean("hide_internal_toolbar", false);
        bundle.putBoolean("from_search_activity", true);
        G0(bundle, "router://main/person_pet_detail_fragment");
    }

    public final void x0(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("media-path", z1l.f12809a.toString());
        bundle.putString("album_title", str);
        bundle.putBoolean("hide_internal_toolbar", false);
        bundle.putBoolean("from_search_activity", true);
        G0(bundle, "router://main/recycle_fragment");
    }

    public final void y0() {
        String[] strArr;
        Intent intent = getIntent();
        if (intent == null) {
            E0(4);
            return;
        }
        this.X = p7b.b("filter-single-jump", false, intent);
        String str = null;
        try {
            strArr = intent.getStringArrayExtra("filter-keyword");
        } catch (Exception e) {
            kg8.o("IntentUtils", "getStringArrayExtra, catch error. key = filter-keyword, e=", e);
            strArr = null;
        }
        if (!(strArr == null || strArr.length == 0)) {
            String g = p7b.g(intent, "filter-selection");
            if (strArr.length != 0) {
                StringBuilder sb = new StringBuilder();
                for (String str2 : strArr) {
                    try {
                        sb.append(Uri.parse(str2).getQueryParameter(amj.T));
                        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                        kg8.d("SearchActivity", "[filterKeywords] singleWord = " + str2);
                    } catch (UnsupportedOperationException e2) {
                        kg8.I("SearchActivity", "[filterKeywords] singleUri = " + Uri.parse(str2) + ", Unsupported URI form, " + e2);
                    }
                }
                str = sb.toString().trim();
            }
            if (amj.Y.equalsIgnoreCase(g)) {
                this.P.j(str, true);
            } else {
                this.P.setOnKeywordsSearchListener(this);
                SearchView searchView = this.P;
                searchView.getClass();
                if (strArr.length > 0) {
                    searchView.c();
                    searchView.T = strArr;
                    searchView.j(str, false);
                }
                this.S.i0 = strArr;
            }
            StringBuilder a2 = yxh.a("[initKeywords] singleKeyword : ", str, "; selection : ");
            if (g == null) {
                g = "slot-filter";
            }
            a2.append(g);
            kg8.d("SearchActivity", a2.toString());
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void V(int i) {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void setSubtitle(CharSequence charSequence) {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void x(boolean z) {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void E1(int i, View view) {
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
    }
}
