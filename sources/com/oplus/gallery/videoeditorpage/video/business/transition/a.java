package com.oplus.gallery.videoeditorpage.video.business.transition;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.e08;
import com.oplus.aiunit.vision.oae;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController;
import com.oplus.gallery.videoeditorpage.video.business.transition.TransitionMenuDataAdapter;
import com.oplus.gallery.videoeditorpage.video.business.transition.a;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;

/* compiled from: EditorTransitionState.java */
/* loaded from: classes11.dex */
public final class a implements oae<TransitionItem> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransitionEntity f15843a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ b d;

    public a(int i, TransitionEntity transitionEntity, b bVar, boolean z) {
        this.d = bVar;
        this.f15843a = transitionEntity;
        this.b = i;
        this.c = z;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.oae
    public final void onCancel(TransitionItem transitionItem) {
        TransitionEntity transitionEntity = this.f15843a;
        transitionEntity.setProgress(0);
        transitionEntity.setItemStatus(0);
        this.d.p0().runOnUiThread(new Runnable(this.b) { // from class: com.oplus.aiunit.vision.ew6
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TransitionMenuDataAdapter transitionMenuDataAdapter = ((EditorTransitionUIController) a.this.d.f3646a).E;
                if (transitionMenuDataAdapter != null) {
                    transitionMenuDataAdapter.notifyItemChanged(this.b);
                }
            }
        });
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.videoeditorpage.resource.util.ErrorCode, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.oae
    public final void onError(@NonNull ErrorCode errorCode, TransitionItem transitionItem) {
        TransitionEntity transitionEntity = this.f15843a;
        transitionEntity.setProgress(0);
        transitionEntity.setItemStatus(0);
        this.d.p0().runOnUiThread(new e08(this.b, 2, this, errorCode));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.oae
    public final void onFinish(TransitionItem transitionItem) {
        TransitionEntity transitionEntity = this.f15843a;
        transitionEntity.mergeFrom(transitionItem);
        this.d.p0().runOnUiThread(new Runnable(this.b, transitionEntity, this.c) { // from class: com.oplus.aiunit.vision.dw6
            public final /* synthetic */ int b;
            public final /* synthetic */ TransitionEntity c;
            public final /* synthetic */ boolean d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = a.this.d;
                TransitionMenuDataAdapter transitionMenuDataAdapter = ((EditorTransitionUIController) bVar.f3646a).E;
                if (transitionMenuDataAdapter != null) {
                    transitionMenuDataAdapter.notifyItemChanged(this.b);
                }
                bVar.f1(this.c, bVar.O0(), this.d);
            }
        });
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.oae
    public final void onProgress(int i, TransitionItem transitionItem) {
        this.f15843a.setProgress(transitionItem.getProgress());
        this.d.p0().runOnUiThread(new Runnable(this.b) { // from class: com.oplus.aiunit.vision.cw6
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TransitionMenuDataAdapter transitionMenuDataAdapter = ((EditorTransitionUIController) a.this.d.f3646a).E;
                if (transitionMenuDataAdapter != null) {
                    transitionMenuDataAdapter.notifyItemChanged(this.b);
                }
            }
        });
    }
}
