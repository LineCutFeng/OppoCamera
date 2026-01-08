package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import com.oplus.aiunit.vision.hhd;
import java.util.LinkedList;
import java.util.concurrent.FutureTask;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: NetTaskManager.java */
/* loaded from: classes9.dex */
public final class ihd implements hhd.a {
    public static volatile ihd e;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayMap f5500a = new ArrayMap();
    public final LinkedList<hhd> b = new LinkedList<>();
    public final ArrayMap c = new ArrayMap();
    public final ReentrantReadWriteLock d = new ReentrantReadWriteLock();

    public static ihd c() {
        if (e == null) {
            synchronized (ihd.class) {
                if (e == null) {
                    e = new ihd();
                }
            }
        }
        return e;
    }

    public final void a(hhd hhd) {
        String str = hhd.f11000a;
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        try {
            reentrantReadWriteLock.writeLock().lock();
            this.f5500a.put(str, hhd);
            this.b.addLast(hhd);
            kg8.b("NetTaskManager", 3, "addTaskLast : add task to last ,tag is :" + str);
            e();
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    public final void b(String str) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        try {
            reentrantReadWriteLock.writeLock().lock();
            hhd hhd = (hhd) this.c.remove(str);
            if (hhd != null) {
                hhd.a(true);
            } else {
                this.b.remove((hhd) this.f5500a.remove(str));
            }
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final void d(String str) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        try {
            reentrantReadWriteLock.writeLock().lock();
            kg8.b("NetTaskManager", 3, "finishTask : the task is finish, tag is :" + str);
            this.c.remove(str);
            reentrantReadWriteLock.writeLock().unlock();
            e();
        } catch (Throwable th) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th;
        }
    }

    public final void e() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        try {
            reentrantReadWriteLock.writeLock().lock();
            ArrayMap arrayMap = this.c;
            if (arrayMap.size() < 5) {
                try {
                    hhd poll = this.b.poll();
                    if (poll != null) {
                        String str = poll.f11000a;
                        this.f5500a.remove(str);
                        arrayMap.put(str, poll);
                        kg8.b("NetTaskManager", 3, "runIfFree : the task will run. task tag is : " + str);
                        poll.b = this;
                        poll.c = (FutureTask) jhd.a().f5898a.submit(poll);
                    }
                } catch (Exception e2) {
                    kg8.l("NetTaskManager", 3, "runIfFree", e2);
                }
            }
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }
}
