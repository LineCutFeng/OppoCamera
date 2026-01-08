package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.Window;
import android.widget.ImageView;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.coloros.gallery3d.app.manager.AppModule;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.oplus.aiunit.vision.ale;
import com.oplus.gallery.business_lib.supertext.a;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController;
import com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoCustomTrimTouchView;
import com.oplus.supertext.core.view.ExtractionIconView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class x4i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11967a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x4i(Object obj, int i) {
        this.f11967a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaInfo mediaInfo;
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = null;
        boolean z = true;
        boolean z2 = false;
        switch (this.f11967a) {
            case 0:
                ProcessLifecycleOwner.delayedPauseRunnable$lambda$0((ProcessLifecycleOwner) this.b);
                return;
            case 1:
                AppModule appModule = (AppModule) this.b;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                ArrayList<NetworkMonitor.b> arrayList = NetworkMonitor.f15575a;
                CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                if (i5i.c()) {
                    vid.g(false);
                }
                wid.f11707a.b(new v41(appModule));
                return;
            case 2:
                FeedbackActivity.b((FeedbackActivity) this.b);
                return;
            case 3:
                Set set = (Set) this.b;
                String str = dg2.f3253a;
                ale ale = ale.f1978a;
                synchronized (ale.class) {
                    Intrinsics.checkNotNullParameter(set, "allBucketIds");
                    if (ale.c.isEmpty()) {
                        ale.c = CollectionsKt.toMutableList((Collection) pdb.a(ale.a[].class, ale.b));
                    }
                    if (!ale.c.isEmpty()) {
                        HashSet hashSet = new HashSet();
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (ale.a aVar : ale.c) {
                            if (!set.contains(Integer.valueOf(aVar.b()))) {
                                arrayList2.add(aVar);
                            } else if (aVar.a() == 1) {
                                hashSet.add(Integer.valueOf(aVar.b()));
                            } else {
                                hashSet2.add(Integer.valueOf(aVar.b()));
                            }
                        }
                        if (!hashSet.isEmpty()) {
                            zb0.q().p(hashSet);
                        }
                        if (!hashSet2.isEmpty()) {
                            zb0.q().o(hashSet2);
                        }
                        if (ale.c.size() != arrayList2.size()) {
                            pdb.b(ale.b, arrayList2);
                            ale.c = arrayList2;
                        }
                    }
                }
                return;
            case 4:
                BaseListFragment baseListFragment = (BaseListFragment) this.b;
                KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
                Intrinsics.checkNotNullParameter(baseListFragment, "this$0");
                baseListFragment.h4();
                return;
            case 5:
                lin lin = (lin) this.b;
                Intrinsics.checkNotNullParameter(lin, "this$0");
                lin.d.close();
                return;
            case 6:
                m50 m50 = (m50) this.b;
                Intrinsics.checkNotNullParameter(m50, "this$0");
                m50.n0();
                return;
            case 7:
                jt6 jt6 = (jt6) this.b;
                Intrinsics.checkNotNullParameter(jt6, "this$0");
                a aVar2 = jt6.v;
                aVar2.m(dhl.INSTANCE);
                aVar2.k(ehl.INSTANCE);
                return;
            case 8:
                muc muc = (muc) this.b;
                xtc f = lvc.f(muc.q, muc.b);
                xtc xtc = muc.o;
                f.h = xtc.h;
                f.i = xtc.i;
                if (xtc.equals(f)) {
                    kg8.e("MemoriesManager", "checkPhoto MemoriesInfo is same.", null);
                    return;
                }
                muc.o = f.f();
                ArrayList arrayList3 = new ArrayList();
                ArrayList<MediaInfo> arrayList4 = muc.p.m;
                kg8.e("MemoriesManager", "checkPhoto allList.size = " + arrayList4.size(), null);
                if (!arrayList4.isEmpty()) {
                    for (MediaInfo mediaInfo2 : arrayList4) {
                        if (mediaInfo2 != null) {
                            ArrayList arrayList5 = muc.o.m;
                            String str2 = mediaInfo2.mPath;
                            Iterator it = arrayList5.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    mediaInfo = (MediaInfo) it.next();
                                    if (mediaInfo == null || (!TextUtils.equals(mediaInfo.mPath, str2) && !TextUtils.equals(mediaInfo.mUri, str2))) {
                                    }
                                } else {
                                    mediaInfo = null;
                                }
                            }
                            if (mediaInfo == null) {
                                arrayList3.add(mediaInfo2);
                                if (mediaInfo2.mIsCover) {
                                    z2 = true;
                                }
                                kg8.e("MemoriesManager", "checkPhoto should remove info = " + mediaInfo2, null);
                            }
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (z2) {
                            MediaInfo mediaInfo3 = muc.o.l;
                            if (mediaInfo3 != null) {
                                MediaInfo e = muc.e(mediaInfo3.mPath);
                                if (e == null || !e.mInVideo) {
                                    muc.g();
                                } else {
                                    e.mIsCover = true;
                                    muc.p.l = e;
                                }
                            } else {
                                muc.g();
                            }
                        }
                        Handler handler = muc.c;
                        Message obtainMessage = handler.obtainMessage(10);
                        obtainMessage.obj = arrayList3;
                        handler.sendMessage(obtainMessage);
                    }
                }
                kg8.e("MemoriesManager", "checkPhoto end", null);
                return;
            case 9:
                BaseAdapter baseAdapter = (BaseAdapter) this.b;
                Intrinsics.checkNotNullParameter(baseAdapter, "this$0");
                int size = baseAdapter.c.size();
                int i = baseAdapter.f;
                if (i < 0 || i >= size) {
                    z = false;
                }
                if (z) {
                    baseAdapter.f15718a.smoothScrollToPosition(i);
                    return;
                }
                return;
            case 10:
                EditorRingtoneUIController editorRingtoneUIController = (EditorRingtoneUIController) this.b;
                Intrinsics.checkNotNullParameter(editorRingtoneUIController, "this$0");
                GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView2 = editorRingtoneUIController.x;
                if (galleryVideoCustomTrimTouchView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                } else {
                    galleryVideoCustomTrimTouchView = galleryVideoCustomTrimTouchView2;
                }
                galleryVideoCustomTrimTouchView.getClass();
                galleryVideoCustomTrimTouchView.s = Math.min(editorRingtoneUIController.v, editorRingtoneUIController.E / 1000);
                long max = Math.max(1000L, editorRingtoneUIController.u);
                long j = galleryVideoCustomTrimTouchView.s;
                if (1000 + max > j) {
                    max = j;
                }
                if (max >= j) {
                    galleryVideoCustomTrimTouchView.h = 1.0f;
                } else {
                    galleryVideoCustomTrimTouchView.h = ((float) max) / ((float) j);
                }
                int width = galleryVideoCustomTrimTouchView.getWidth() - (galleryVideoCustomTrimTouchView.e * 2);
                galleryVideoCustomTrimTouchView.g0 = width;
                int i2 = galleryVideoCustomTrimTouchView.q * 2;
                int i3 = width - i2;
                galleryVideoCustomTrimTouchView.p = i3;
                galleryVideoCustomTrimTouchView.g = (float) ((int) Math.floor((double) ((((float) i3) * galleryVideoCustomTrimTouchView.h) + ((float) i2) + 0.5f)));
                galleryVideoCustomTrimTouchView.l = 0.0f;
                galleryVideoCustomTrimTouchView.k = 0.0f;
                galleryVideoCustomTrimTouchView.i = 0.0f;
                galleryVideoCustomTrimTouchView.j = (float) galleryVideoCustomTrimTouchView.g0;
                int i4 = galleryVideoCustomTrimTouchView.q;
                galleryVideoCustomTrimTouchView.r = (float) (i4 * 2);
                galleryVideoCustomTrimTouchView.f = (float) i4;
                long s = editorRingtoneUIController.o0().f15787a.s();
                editorRingtoneUIController.s0(s);
                editorRingtoneUIController.t0((long) Math.max((double) (s - editorRingtoneUIController.q0()), 0.0d));
                return;
            case 11:
                EditorWallpaperTrimUIController editorWallpaperTrimUIController = (EditorWallpaperTrimUIController) this.b;
                int i5 = EditorWallpaperTrimUIController.b0;
                Intrinsics.checkNotNullParameter(editorWallpaperTrimUIController, "this$0");
                Context context = editorWallpaperTrimUIController.s;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                Window window = ((Activity) context).getWindow();
                boolean J = editorWallpaperTrimUIController.t.J();
                Context context2 = editorWallpaperTrimUIController.s;
                ImageView imageView = editorWallpaperTrimUIController.z;
                if (J) {
                    kg8.c("EditorWallpaperTrimUIController", 3, uw6.INSTANCE);
                    imageView.setSelected(true);
                    imageView.setContentDescription(context2.getString(R$string.videoeditor_editor_pause_description));
                    window.addFlags(128);
                    return;
                }
                kg8.c("EditorWallpaperTrimUIController", 3, vw6.INSTANCE);
                imageView.setSelected(false);
                imageView.setContentDescription(context2.getString(R$string.videoeditor_editor_play_description));
                window.clearFlags(128);
                return;
            default:
                ExtractionIconView extractionIconView = (ExtractionIconView) this.b;
                int i6 = mm7.b;
                Intrinsics.checkNotNullParameter(extractionIconView, "this$0");
                extractionIconView.setMinAndMaxFrame(47, 60);
                extractionIconView.setRepeatCount(0);
                extractionIconView.playAnimation();
                return;
        }
    }
}
