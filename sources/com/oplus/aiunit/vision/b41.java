package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.EditText;
import com.coloros.gallery3d.app.manager.AppModule;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libpay.upgrade.http.CloudUpgradeRepository;
import com.heytap.cloudkit.libpay.upgrade.http.response.CloudSpaceProductResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.SpaceProductBaseInfo;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayMoreViewModel;
import com.oplus.aiunit.vision.uo3;
import com.oplus.channel.client.ClientProxy;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionInputDialogFragment;
import com.oplus.gallery.videoeditorpage.video.business.trim.a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b41 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2211a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b41(Object obj, int i) {
        this.f2211a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        switch (this.f2211a) {
            case 0:
                AppModule appModule = (AppModule) this.b;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                y41 y41 = y41.f12395a;
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41, null, null, new r41(null), 3, null);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, null, null, new s41(appModule, null), 3, null);
                Job unused3 = BuildersKt__Builders_commonKt.launch$default(y41, null, null, new t41(appModule, null), 3, null);
                Job unused4 = BuildersKt__Builders_commonKt.launch$default(y41, null, null, new u41(appModule, null), 3, null);
                return;
            case 1:
                CloudPayMoreViewModel cloudPayMoreViewModel = (CloudPayMoreViewModel) this.b;
                cloudPayMoreViewModel.getClass();
                CloudBaseResponse<CloudSpaceProductResponse> cloudSpaceProductInfo = CloudUpgradeRepository.getCloudSpaceProductInfo();
                el3.a("CloudPayMoreViewModel", "getCloudSpaceProductInfo " + cloudSpaceProductInfo);
                CloudSpaceProductResponse cloudSpaceProductResponse = cloudSpaceProductInfo.data;
                if (cloudSpaceProductResponse != null) {
                    SpaceProductBaseInfo.TipsVO tips = cloudSpaceProductResponse.getTips();
                    if (tips != null) {
                        cloudPayMoreViewModel.z(new uo3.a(tips.getTitle(), tips.getContent()));
                        return;
                    }
                    CloudSpaceProductResponse cloudSpaceProductResponse2 = cloudSpaceProductInfo.data;
                    uo3.d dVar = new uo3.d(cloudSpaceProductResponse2, false);
                    dVar.d = cloudSpaceProductResponse2.getIdentityDesc();
                    dVar.c = cloudSpaceProductInfo.data.getShowQuota().longValue();
                    cloudPayMoreViewModel.z(dVar);
                    return;
                }
                cloudPayMoreViewModel.z(new uo3.b());
                return;
            case 2:
                ez6 ez6 = (ez6) this.b;
                dz6<T> dz6 = ez6.d;
                if (dz6 != 0) {
                    V v = dz6.f3483a;
                    if (v != 0) {
                        synchronized (ez6) {
                            Iterator it = new ArrayList(ez6.f3901a).iterator();
                            while (it.hasNext()) {
                                ((bz6) it.next()).onResult(v);
                            }
                        }
                        return;
                    }
                    Throwable th = dz6.b;
                    synchronized (ez6) {
                        ArrayList arrayList = new ArrayList(ez6.b);
                        if (arrayList.isEmpty()) {
                            l0c.c("EffectiveAnimation encountered an error but no failure listener was added:", th);
                            return;
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((bz6) it2.next()).onResult(th);
                        }
                        return;
                    }
                }
                return;
            case 3:
                ClientProxy.c((ClientProxy) this.b);
                return;
            case 4:
                thj thj = (thj) this.b;
                int i3 = thj.j;
                Intrinsics.checkNotNullParameter(thj, "this$0");
                View view = thj.b;
                if (view != null) {
                    view.setForeground(null);
                    return;
                }
                return;
            case 5:
                lrd.a((zrd) this.b);
                return;
            case 6:
                PhotoBrightenSection photoBrightenSection = (PhotoBrightenSection) this.b;
                int i4 = PhotoBrightenSection.r;
                Intrinsics.checkNotNullParameter(photoBrightenSection, "this$0");
                PhotoPager d0 = photoBrightenSection.d0();
                if (d0 != null) {
                    d0.postOnAnimation(new c41(photoBrightenSection, 2));
                    return;
                }
                return;
            case 7:
                AIRepairSection aIRepairSection = (AIRepairSection) this.b;
                doj doj = AIRepairSection.y;
                Intrinsics.checkNotNullParameter(aIRepairSection, "this$0");
                aIRepairSection.z0();
                return;
            case 8:
                CaptionInputDialogFragment captionInputDialogFragment = (CaptionInputDialogFragment) this.b;
                int i5 = CaptionInputDialogFragment.B;
                Intrinsics.checkNotNullParameter(captionInputDialogFragment, "this$0");
                if (!captionInputDialogFragment.u) {
                    int dimensionPixelOffset = captionInputDialogFragment.getResources().getDimensionPixelOffset(R$dimen.videoeditor_caption_layout_height);
                    EditText editText = captionInputDialogFragment.k;
                    if (editText != null) {
                        i = editText.getHeight();
                    } else {
                        i = 0;
                    }
                    int dimensionPixelOffset2 = captionInputDialogFragment.getResources().getDimensionPixelOffset(R$dimen.videoeditor_caption_input_edit_text_height);
                    if (i > dimensionPixelOffset2) {
                        i2 = i - dimensionPixelOffset2;
                    } else {
                        i2 = 0;
                    }
                    captionInputDialogFragment.P1(i2 + dimensionPixelOffset, false);
                    return;
                }
                return;
            default:
                ((a) this.b).y = false;
                return;
        }
    }
}
