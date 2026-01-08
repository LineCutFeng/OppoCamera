package com.oplus.gallery.sharepage.sendbynearby;

import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.cpj;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.hwh;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.ovj;
import com.oplus.aiunit.vision.q6k;
import com.oplus.aiunit.vision.rvj;
import com.oplus.aiunit.vision.tb5;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.xs7;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.R$string;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: SendByNearbyShare.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0017\u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fRN\u0010\u0019\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u001a\u0012\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006("}, d2 = {"Lcom/oplus/gallery/sharepage/sendbynearby/SendByNearbyShare;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "enable", "", "setTouchable", "Lcom/oplus/aiunit/vision/cpj;", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/aiunit/vision/cpj;", "getSecurityShareHelper", "()Lcom/oplus/aiunit/vision/cpj;", "setSecurityShareHelper", "(Lcom/oplus/aiunit/vision/cpj;)V", "securityShareHelper", "Lkotlin/Function2;", "Landroid/app/Activity;", "Lkotlin/Function1;", "", "Lcom/oplus/aiunit/vision/fue;", "b", "Lkotlin/jvm/functions/Function2;", "getDownloadOriginalPhotoTrigger", "()Lkotlin/jvm/functions/Function2;", "setDownloadOriginalPhotoTrigger", "(Lkotlin/jvm/functions/Function2;)V", "downloadOriginalPhotoTrigger", "Lcom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel;", "n", "Lcom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel;", "getViewModel", "()Lcom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel;", "setViewModel", "(Lcom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel;)V", "viewModel", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSendByNearbyShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendByNearbyShare.kt\ncom/oplus/gallery/sharepage/sendbynearby/SendByNearbyShare\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,311:1\n1#2:312\n*E\n"})
/* loaded from: classes10.dex */
public final class SendByNearbyShare extends ConstraintLayout {
    public static final /* synthetic */ int o = 0;

    /* renamed from: a  reason: collision with root package name */
    public cpj f15478a;
    public Function2<? super Activity, ? super Function1<? super Set<fue>, Unit>, Unit> b;
    public GalleryShareDialog c;
    public lsj<fue> d;
    public Intent e;
    public final View f;
    public final TextView g;
    public final ImageView h;
    public BaseActivity i;
    public final iwh j = tb5.f10271a.c(4, "SendByNearbyShare");
    public ResolveInfo k;
    public Dialog l;
    public q6k m;
    public ShareInnerViewModel n;

    /* compiled from: SendByNearbyShare.kt */
    @SourceDebugExtension({"SMAP\nSendByNearbyShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendByNearbyShare.kt\ncom/oplus/gallery/sharepage/sendbynearby/SendByNearbyShare$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,311:1\n1#2:312\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a {
        public static ResolveInfo a(Context context, Intent intent) {
            ComponentName componentName;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            String string = Settings.Secure.getString(context.getContentResolver(), context.getString(R$string.main_config_nearby_sharing_component_key));
            if (TextUtils.isEmpty(string)) {
                string = context.getString(R$string.main_config_nearby_sharing_component);
            }
            if (!TextUtils.isEmpty(string) && string != null) {
                componentName = ComponentName.unflattenFromString(string);
            } else {
                componentName = null;
            }
            if (componentName == null) {
                return null;
            }
            Intent intent2 = new Intent(intent);
            intent2.setComponent(componentName);
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.resolveActivity(intent2, 128);
            }
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SendByNearbyShare(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        hwh hwh = tb5.f10271a;
        LayoutInflater.from(context).inflate(R$layout.main_resolver_dialog_send_nearbyshare, this);
        View findViewById = findViewById(R$id.open_nearbyshare_group);
        if (findViewById != null) {
            bt7.d(new xs7(findViewById, 0), findViewById);
        } else {
            findViewById = null;
        }
        this.f = findViewById;
        this.g = (TextView) findViewById(R$id.open_nearbyshare_title_tv);
        this.h = (ImageView) findViewById(R$id.nearbyshare_icon_image_view);
    }

    public static final void a(SendByNearbyShare sendByNearbyShare) {
        if (sendByNearbyShare.k == null) {
            kg8.K("SendByNearbyShare", "handleShareAction. resolveInfo is null, skip.", null);
            return;
        }
        lsj<fue> lsj = sendByNearbyShare.d;
        if (lsj != null) {
            AtomicInteger atomicInteger = lsj.h;
            Set<fue> h = lsj.h(false);
            ShareInnerViewModel shareInnerViewModel = sendByNearbyShare.n;
            if (shareInnerViewModel != null) {
                shareInnerViewModel.g0(h);
            }
        }
        kg8.e("SendByNearbyShare", "onItemClick : " + sendByNearbyShare.k, null);
        Intent intent = new Intent(sendByNearbyShare.e);
        intent.addFlags(50331648);
        ResolveInfo resolveInfo = sendByNearbyShare.k;
        Intrinsics.checkNotNull(resolveInfo);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        Intrinsics.checkNotNullExpressionValue(activityInfo, "activityInfo");
        intent.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
        try {
            sendByNearbyShare.getContext().startActivity(intent);
        } catch (Exception e) {
            mq1.b("OnItemClick, e: ", e, "SendByNearbyShare", null);
        }
        Dialog dialog = sendByNearbyShare.l;
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        kg8.F("SendByNearbyShare", "handleShareAction nearby share:");
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new ovj(sendByNearbyShare, null), 3, null);
    }

    public final void b() {
        BaseActivity baseActivity = this.i;
        if (this.k == null || baseActivity == null) {
            kg8.K("SendByNearbyShare", "onItemClick. resolveInfo or activity is null, skip.", null);
        } else if (e8k.g()) {
            kg8.K("SendByNearbyShare", "onItemClick. fast double click, skip.", null);
        } else {
            Function2<? super Activity, ? super Function1<? super Set<fue>, Unit>, Unit> function2 = this.b;
            if (function2 != null) {
                function2.invoke(baseActivity, new rvj(this));
            }
        }
    }

    public final void c() {
        Intent intent = this.e;
        if (intent != null) {
            if (this.k == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.k = a.a(context, intent);
            }
            ResolveInfo resolveInfo = this.k;
            if (resolveInfo != null) {
                CharSequence loadLabel = resolveInfo.activityInfo.loadLabel(getContext().getPackageManager());
                if (TextUtils.isEmpty(loadLabel)) {
                    kg8.o("SendByNearbyShare", "updateIconAndText, loadLabel is empty", null);
                    loadLabel = "";
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = getContext().getString(R$string.main_resolver_share);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String b = gg8.b(new Object[]{loadLabel}, 1, string, "format(...)");
                TextView textView = this.g;
                if (textView != null) {
                    textView.setText(b);
                }
                Drawable loadIcon = resolveInfo.activityInfo.loadIcon(getContext().getPackageManager());
                if (loadIcon == null) {
                    kg8.o("SendByNearbyShare", "updateIconAndText, loadIcon is null", null);
                }
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.setImageDrawable(loadIcon);
                }
            }
        }
    }

    public final void d(Intent intent) {
        if (intent != null) {
            this.e = intent;
            if (this.k == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ResolveInfo a2 = a.a(context, intent);
                this.k = a2;
                if (a2 == null) {
                    kg8.e("SendByNearbyShare", "updateShareIntent: no nearby share", null);
                    setVisibility(8);
                }
            }
        }
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super android.app.Activity, ? super kotlin.jvm.functions.Function1<? super java.util.Set<com.oplus.aiunit.vision.fue>, kotlin.Unit>, kotlin.Unit>, kotlin.jvm.functions.Function2<android.app.Activity, kotlin.jvm.functions.Function1<? super java.util.Set<com.oplus.aiunit.vision.fue>, kotlin.Unit>, kotlin.Unit> */
    public final Function2<Activity, Function1<? super Set<fue>, Unit>, Unit> getDownloadOriginalPhotoTrigger() {
        return this.b;
    }

    public final cpj getSecurityShareHelper() {
        return this.f15478a;
    }

    public final ShareInnerViewModel getViewModel() {
        return this.n;
    }

    public final void setDownloadOriginalPhotoTrigger(Function2<? super Activity, ? super Function1<? super Set<fue>, Unit>, Unit> function2) {
        this.b = function2;
    }

    public final void setSecurityShareHelper(cpj cpj) {
        this.f15478a = cpj;
    }

    public final void setTouchable(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        setAlpha(f);
        View view = this.f;
        if (view != null) {
            view.setEnabled(z);
        }
        if (view != null) {
            view.setClickable(z);
        }
    }

    public final void setViewModel(ShareInnerViewModel shareInnerViewModel) {
        this.n = shareInnerViewModel;
    }
}
