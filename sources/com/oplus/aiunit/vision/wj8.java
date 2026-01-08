package com.oplus.aiunit.vision;

import android.app.Activity;
import android.graphics.Bitmap;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.ula;
import com.oplus.aiunit.vision.z8d;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.stdmpp.pixelatesdk.PicPrivacyParser;
import java.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.filefilter.AgeFileFilter;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class wj8 implements n2l.a, ula.a, IOSupplier, z8d.a, COUICheckBox.OnStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f11717a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wj8(Object obj, Object obj2) {
        this.f11717a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public void b() {
        dk8 dk8 = (dk8) this.f11717a;
        Activity activity = (Activity) this.b;
        Intrinsics.checkNotNullParameter(dk8, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        dk8.getClass();
        dk8.i(activity);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.gallery.foundation.util.storage.OplusEnvironment$StorageType */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.gallery.foundation.util.storage.StorageLimitHelper$State */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.z8d.a
    public void c(OplusEnvironment.StorageType storageType, StorageLimitHelper.State state) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) this.f11717a;
        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) this.b;
        Intrinsics.checkNotNullParameter(objectRef, "$storageType");
        Intrinsics.checkNotNullParameter(objectRef2, "$storageState");
        Intrinsics.checkNotNull(storageType);
        objectRef.element = storageType;
        Intrinsics.checkNotNull(state);
        objectRef2.element = state;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        return AgeFileFilter.a((AgeFileFilter) this.f11717a, (Path) this.b);
    }

    @Override // com.coui.appcompat.checkbox.COUICheckBox.OnStateChangeListener
    public void onStateChanged(COUICheckBox cOUICheckBox, int i) {
        NotificationAction.a.C0771a aVar = (NotificationAction.a.C0771a) this.f11717a;
        Intrinsics.checkNotNullParameter(aVar, "$viewData");
        ((gkd) aVar).getClass();
        ((COUICheckBox) this.b).isChecked();
        throw null;
    }

    @Override // com.oplus.aiunit.vision.ula.a
    public void onSuccess(PicPrivacyParser.InitResult initResult) {
        q6d q6d = (q6d) this.f11717a;
        ula ula = q6d.S;
        fyj fyj = (fyj) ula;
        fyj.b(q6d.b.v0().getApplicationContext(), (Bitmap) this.b, new tla() { // from class: com.oplus.aiunit.vision.l6d
            @Override // com.oplus.aiunit.vision.tla
            public final void a(boolean z, boolean z2) {
                q6d q6d2 = q6d.this;
                q6d2.getClass();
                if (!z || z2) {
                    q6d2.o0();
                    return;
                }
                ula ula2 = q6d2.S;
                if (ula2 == null) {
                    kg8.K("MosaicSheet", "mSensitiveMosaicExecutor is null", null);
                    q6d2.o0();
                    return;
                }
                fyj fyj2 = (fyj) ula2;
                fyj2.d = new ui7(q6d2);
                PicPrivacyParser picPrivacyParser = fyj2.b;
                if (picPrivacyParser != null) {
                    picPrivacyParser.parseSensitiveRegionsAsync(((Number) fyj2.g.getValue()).longValue(), (PicPrivacyParser.CallBack2) fyj2.i.getValue());
                } else {
                    kg8.o("SensitiveMosaicExecutor", "[parseSensitiveRegionAsync] need init picture privacy parser", null);
                }
            }
        });
    }
}
