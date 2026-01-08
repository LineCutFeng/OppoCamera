package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Process;
import android.os.UserHandle;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.media3.common.util.Util;
import androidx.recyclerview.widget.RecyclerView;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.ec3;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import com.platform.usercenter.basic.core.mvvm.NetworkBoundResource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g9n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4484a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g9n(int i, Object obj, Object obj2) {
        this.f4484a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ReentrantReadWriteLock reentrantReadWriteLock;
        boolean z = true;
        switch (this.f4484a) {
            case 0:
                Util.lambda$transformFutureAsync$1((SettableFuture) this.b, (ListenableFuture) this.c);
                return;
            case 1:
                hlk.a((SidePaneAdapter) this.b, (RecyclerView.ItemAnimator) this.c);
                return;
            case 2:
                ((CloudIOScheduler) this.b).lambda$deleteByDataType$14((CloudDataType) this.c);
                return;
            case 3:
                ec3 ec3 = (ec3) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                Object obj = ec3.l;
                ec3.getClass();
                m8j.a("ClientConnection", "tryConnect: start connect on async thread.");
                ReentrantReadWriteLock reentrantReadWriteLock2 = ec3.m;
                reentrantReadWriteLock2.writeLock().lock();
                if (ec3.j == 2) {
                    try {
                        m8j.g("ClientConnection", "tryConnect: Already connected, do not reconnect again.");
                        reentrantReadWriteLock2.writeLock().unlock();
                        return;
                    } catch (Throwable th) {
                        ec3.m.writeLock().unlock();
                        throw th;
                    }
                } else if (ec3.j == 1) {
                    try {
                        m8j.g("ClientConnection", "tryConnect: Already do connecting, do not reconnect again.");
                        reentrantReadWriteLock2.writeLock().unlock();
                        CountDownLatch countDownLatch2 = ec3.k;
                        if (countDownLatch2 != null) {
                            try {
                                countDownLatch2.await(2, TimeUnit.SECONDS);
                                return;
                            } catch (InterruptedException e) {
                                m8j.c("ClientConnection", "tryConnect: wait to be connected error: ", e);
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        ec3.m.writeLock().unlock();
                        throw th2;
                    }
                } else {
                    try {
                        ec3.j = 1;
                        ec3.k = new CountDownLatch(1);
                        reentrantReadWriteLock2.writeLock().unlock();
                        m8j.a("ClientConnection", "tryConnect: start bind service");
                        Intent intent = new Intent();
                        intent.setAction("deepthinker.intent.action.BIND_INTERFACE_SERVER");
                        intent.setPackage("com.oplus.deepthinker");
                        ec3.a aVar = ec3.e;
                        boolean z2 = ec3.g;
                        Context context = ec3.f3629a;
                        if (z2) {
                            try {
                                Boolean bool = (Boolean) context.getClass().getMethod("bindServiceAsUser", Intent.class, ServiceConnection.class, Integer.TYPE, Handler.class, UserHandle.class).invoke(context, intent, aVar, 1, ec3.c, Process.myUserHandle());
                                if (bool != null) {
                                    z = bool.booleanValue();
                                }
                            } catch (Exception e2) {
                                m8j.c("ClientConnection", "bindService: bindServiceAsUser", e2);
                            }
                        } else {
                            z = context.bindService(intent, 1, ec3.b, aVar);
                        }
                        if (z) {
                            try {
                                try {
                                    ec3.k.await(2, TimeUnit.SECONDS);
                                    reentrantReadWriteLock = ec3.m;
                                    reentrantReadWriteLock.writeLock().lock();
                                    try {
                                        if (ec3.j != 2) {
                                            ec3.j = 3;
                                        }
                                    } catch (Throwable th3) {
                                        ec3.m.writeLock().unlock();
                                        throw th3;
                                    }
                                } catch (InterruptedException e3) {
                                    m8j.c("ClientConnection", "tryConnect: connectBinderPoolService error: ", e3);
                                    reentrantReadWriteLock = ec3.m;
                                    reentrantReadWriteLock.writeLock().lock();
                                    try {
                                        if (ec3.j != 2) {
                                            ec3.j = 3;
                                        }
                                    } catch (Throwable th4) {
                                        ec3.m.writeLock().unlock();
                                        throw th4;
                                    }
                                }
                                reentrantReadWriteLock.writeLock().unlock();
                            } catch (Throwable th5) {
                                ReentrantReadWriteLock reentrantReadWriteLock3 = ec3.m;
                                reentrantReadWriteLock3.writeLock().lock();
                                try {
                                    if (ec3.j != 2) {
                                        ec3.j = 3;
                                    }
                                    reentrantReadWriteLock3.writeLock().unlock();
                                    throw th5;
                                } catch (Throwable th6) {
                                    ec3.m.writeLock().unlock();
                                    throw th6;
                                }
                            }
                        } else {
                            ReentrantReadWriteLock reentrantReadWriteLock4 = ec3.m;
                            reentrantReadWriteLock4.writeLock().lock();
                            try {
                                ec3.j = 3;
                                reentrantReadWriteLock4.writeLock().unlock();
                                CountDownLatch countDownLatch3 = ec3.k;
                                if (countDownLatch3 != null) {
                                    countDownLatch3.countDown();
                                }
                                m8j.g("ClientConnection", "tryConnect: Bind Algorithm Service Failed!");
                            } catch (Throwable th7) {
                                ec3.m.writeLock().unlock();
                                throw th7;
                            }
                        }
                        m8j.a("ClientConnection", "tryConnect: end connect on async thread.");
                        countDownLatch.countDown();
                        return;
                    } catch (Throwable th8) {
                        ec3.m.writeLock().unlock();
                        throw th8;
                    }
                }
            case 4:
                PhotoContainerSection photoContainerSection = (PhotoContainerSection) this.b;
                View view = (View) this.c;
                Intrinsics.checkNotNullParameter(photoContainerSection, "this$0");
                Intrinsics.checkNotNullParameter(view, "$this_showViewDelayed");
                if (photoContainerSection.D().S().z.getValue() instanceof e.c) {
                    PhotoContainerSection.L0(photoContainerSection, view, e.c.d.b.f14637a, false, null, null, null, 30);
                    return;
                }
                return;
            case 5:
                yhi.a((Bitmap) this.b, (ProducerScope) this.c);
                return;
            case 6:
                yyl yyl = (yyl) this.b;
                dx6 dx6 = (dx6) this.c;
                PathInterpolator pathInterpolator = dx6.B0;
                Intrinsics.checkNotNullParameter(yyl, "$texture");
                Intrinsics.checkNotNullParameter(dx6, "this$0");
                dx6.p.c.b0(new wed(yyl.d), true);
                dx6.p.c.Z(true);
                return;
            default:
                ((NetworkBoundResource) this.b).lambda$fetchFromNetwork$5((ApiResponse) this.c);
                return;
        }
    }
}
