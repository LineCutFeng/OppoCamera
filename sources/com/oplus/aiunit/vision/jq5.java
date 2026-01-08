package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import com.oplus.aiunit.vision.vnb;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import com.support.dialog.R$style;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DocItemBottomDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class jq5 extends Lambda implements Function0<a> {
    final /* synthetic */ kq5 this$0;

    /* compiled from: DocItemBottomDialogInterceptor.kt */
    @SourceDebugExtension({"SMAP\nDocItemBottomDialogInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DocItemBottomDialogInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/docconvert/DocItemBottomDialogInterceptor$alertDialog$2$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,94:1\n11065#2:95\n11400#2,3:96\n37#3,2:99\n*S KotlinDebug\n*F\n+ 1 DocItemBottomDialogInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/docconvert/DocItemBottomDialogInterceptor$alertDialog$2$1\n*L\n50#1:95\n50#1:96,3\n50#1:99,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements y2a {

        /* renamed from: a  reason: collision with root package name */
        public vnb f5998a;
        public final /* synthetic */ kq5 b;

        public a(kq5 kq5) {
            this.b = kq5;
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void dismiss() {
            vnb vnb = this.f5998a;
            if (vnb != null) {
                vnb.b();
            }
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void show() {
            boolean z;
            vnb vnb = this.f5998a;
            if (vnb == null || !vnb.f()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                kq5 kq5 = this.b;
                DocType[] docTypeArr = kq5.f;
                ArrayList arrayList = new ArrayList(docTypeArr.length);
                int length = docTypeArr.length;
                int i = 0;
                while (true) {
                    Context context = kq5.e;
                    if (i < length) {
                        arrayList.add(context.getText(docTypeArr[i].getPanelTitleId()));
                        i++;
                    } else {
                        vnb.a aVar = new vnb.a(context, R$style.COUIAlertDialog_Bottom);
                        aVar.f8573a.setItems((CharSequence[]) arrayList.toArray(new CharSequence[0]), (DialogInterface.OnClickListener) new r3b(kq5, 1));
                        aVar.l(R$string.common_cancel, new hq5());
                        aVar.k(kq5.g);
                        aVar.g(new iq5());
                        vnb vnb2 = (vnb) aVar.a();
                        vnb2.k();
                        this.f5998a = vnb2;
                        return;
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final int type() {
            return -1;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jq5(kq5 kq5) {
        super(0);
        this.this$0 = kq5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a invoke() {
        return new a(this.this$0);
    }
}
