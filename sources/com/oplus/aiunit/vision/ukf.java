package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.view.Display;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.concisephotopage.ui.section.reactivefold.PhotoContinuationPageSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoContinuationPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import com.support.appcompat.R$anim;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContinuationPageSection.kt */
/* loaded from: classes8.dex */
public final class ukf extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoContinuationPageSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ukf(PhotoContinuationPageSection photoContinuationPageSection) {
        super(1);
        this.this$0 = photoContinuationPageSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            PhotoContinuationPageSection photoContinuationPageSection = this.this$0;
            PhotoContinuationPageManagementViewModel.a value = photoContinuationPageSection.e.c.getValue();
            if (value == null) {
                kg8.i("PhotoContinuationPageSection", wkf.INSTANCE, 2);
            } else if (PhotoContinuationPageSection.a.f13901a[value.f14629a.ordinal()] == 1) {
                FragmentActivity activity = ((PhotoFragment) photoContinuationPageSection.f13946a.w1()).getActivity();
                if (activity != null) {
                    photoContinuationPageSection.d.postDelayed(new Runnable(activity, value) { // from class: com.oplus.aiunit.vision.tkf
                        public final /* synthetic */ FragmentActivity b;
                        public final /* synthetic */ PhotoContinuationPageManagementViewModel.a c;

                        {
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object obj;
                            int i;
                            v6j b;
                            Class<?> a2;
                            Display display;
                            PhotoContinuationPageSection photoContinuationPageSection2 = PhotoContinuationPageSection.this;
                            Intrinsics.checkNotNullParameter(photoContinuationPageSection2, "this$0");
                            FragmentActivity fragmentActivity = this.b;
                            Intrinsics.checkNotNullParameter(fragmentActivity, "$activity");
                            PhotoContinuationPageManagementViewModel.a aVar = this.c;
                            Intrinsics.checkNotNullParameter(aVar, "$continuationInfo");
                            Bundle bundle = aVar.b;
                            photoContinuationPageSection2.getClass();
                            try {
                                Result.Companion companion = Result.Companion;
                                PhotoReactiveFoldViewModel.a value2 = photoContinuationPageSection2.f.e.getValue();
                                if (value2 == null || (display = value2.b) == null) {
                                    i = 0;
                                } else {
                                    i = display.getDisplayId();
                                }
                                b = u6j.f10683a.b(new pkh("router://photopage/cshot_activity"));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                            }
                            if (!(b == null || (a2 = b.a()) == null)) {
                                ActivityOptions makeBasic = ActivityOptions.makeBasic();
                                makeBasic.setLaunchDisplayId(i);
                                Bundle bundle2 = makeBasic.toBundle();
                                Intent intent = new Intent(fragmentActivity, a2);
                                intent.addFlags(268435456);
                                intent.putExtras(bundle);
                                fragmentActivity.startActivity(intent, bundle2);
                                fragmentActivity.overridePendingTransition(R$anim.coui_open_slide_enter, R$anim.coui_open_slide_exit);
                                obj = Result.m99constructorimpl(Unit.INSTANCE);
                                Throwable r7 = Result.m102exceptionOrNullimpl(obj);
                                if (r7 != null) {
                                    jq.a("[startCshotPage] it:", r7, "PhotoContinuationPageSection", null);
                                }
                            }
                            PhotoContinuationPageManagementViewModel photoContinuationPageManagementViewModel = photoContinuationPageSection2.e;
                            photoContinuationPageManagementViewModel.getClass();
                            kg8.i("PhotoContinuationPageManagementViewModel", rkf.INSTANCE, 2);
                            bd2.f(photoContinuationPageManagementViewModel.c, null);
                        }
                    }, 500);
                }
            } else {
                kg8.o("PhotoContinuationPageSection", "[tryStartPage] can't find continuationStyle", null);
            }
        }
    }
}
