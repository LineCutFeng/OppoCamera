package com.baidu.platform.comapi.longlink;

import com.baidu.platform.comapi.exception.ComInitException;
import com.baidu.platform.comapi.exception.InvalidComException;
import com.baidu.platform.comjni.base.longlink.NALongLink;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class LongLinkClient {

    /* renamed from: a  reason: collision with root package name */
    private int f1079a;
    private long b;
    private int c;

    private LongLinkClient(long j, int i) {
        this.b = j;
        this.f1079a = i;
    }

    public static LongLinkClient create() {
        long create = NALongLink.create();
        if (create != 0) {
            return new LongLinkClient(create);
        }
        throw new ComInitException("LongLink Component created failed!");
    }

    public synchronized int getRequestId() {
        return this.c;
    }

    public boolean init(String str, String str2) {
        if (isValid()) {
            return NALongLink.init(this.b, str, str2);
        }
        throw new InvalidComException();
    }

    public boolean isValid() {
        if (this.b != 0) {
            return true;
        }
        return false;
    }

    public synchronized boolean register(LongLinkDataCallback longLinkDataCallback) {
        if (isValid()) {
        } else {
            throw new InvalidComException();
        }
        return NALongLink.register(this.b, this.f1079a, longLinkDataCallback);
    }

    public int release() {
        if (!isValid() || NALongLink.release(this.b) > 0) {
            return -1;
        }
        this.b = 0;
        return -1;
    }

    public synchronized ELongLinkStatus sendData(byte[] bArr) {
        ELongLinkStatus eLongLinkStatus;
        if (isValid()) {
            this.c++;
            eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendData(this.b, this.f1079a, this.c, bArr)];
            eLongLinkStatus.setRequestId(this.c);
        } else {
            throw new InvalidComException();
        }
        return eLongLinkStatus;
    }

    public synchronized ELongLinkStatus sendFileData(String str, ArrayList<LongLinkFileData> arrayList) {
        ELongLinkStatus eLongLinkStatus;
        if (isValid()) {
            this.c++;
            eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendFileData(this.b, this.f1079a, this.c, str, arrayList)];
            eLongLinkStatus.setRequestId(this.c);
        } else {
            throw new InvalidComException();
        }
        return eLongLinkStatus;
    }

    public void setModuleId(int i) {
        this.f1079a = i;
    }

    public boolean start() {
        if (isValid()) {
            return NALongLink.start(this.b);
        }
        throw new InvalidComException();
    }

    public void stop() {
        if (isValid()) {
            NALongLink.stop(this.b);
            return;
        }
        throw new InvalidComException();
    }

    public synchronized boolean unRegister(LongLinkDataCallback longLinkDataCallback) {
        if (isValid()) {
        } else {
            throw new InvalidComException();
        }
        return NALongLink.unRegister(this.b, this.f1079a, longLinkDataCallback);
    }

    private LongLinkClient(long j) {
        this.b = j;
    }

    public static LongLinkClient create(int i) {
        long create = NALongLink.create();
        if (create != 0) {
            return new LongLinkClient(create, i);
        }
        throw new ComInitException("LongLink Component created failed!");
    }
}
