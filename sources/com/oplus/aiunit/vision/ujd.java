package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import java.nio.Buffer;

/* compiled from: NoFilter.java */
/* loaded from: classes11.dex */
public final class ujd extends np1 {
    public ujd() {
        int c = gq1.c("attribute vec4 vPosition;\nattribute vec2 inputTextureCoordinate;\nvarying vec2 textureCoordinate;\nvoid main()\n           {\n             gl_Position = vPosition;\n             textureCoordinate = inputTextureCoordinate;\n           }", "precision mediump float;\nvarying vec2 textureCoordinate;\nuniform sampler2D vTexture;\n\nvoid main()\n {\n   gl_FragColor = texture2D( vTexture, textureCoordinate );\n }");
        this.f7691a = c;
        this.d = GLES20.glGetUniformLocation(c, "vTexture");
        this.e = GLES20.glGetAttribLocation(this.f7691a, "vPosition");
        this.f = GLES20.glGetAttribLocation(this.f7691a, "inputTextureCoordinate");
        this.b = wy7.f11906a;
        this.c = wy7.b;
    }

    @Override // com.oplus.aiunit.vision.np1
    public final void c() {
        GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 8, (Buffer) this.b);
        GLES20.glVertexAttribPointer(this.f, 2, 5126, false, 8, (Buffer) this.c);
    }

    @Override // com.oplus.aiunit.vision.np1
    public final void e() {
    }
}
