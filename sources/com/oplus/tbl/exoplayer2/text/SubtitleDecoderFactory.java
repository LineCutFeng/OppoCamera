package com.oplus.tbl.exoplayer2.text;

import com.oplus.aiunit.vision.lda;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.text.cea.Cea608Decoder;
import com.oplus.tbl.exoplayer2.text.cea.Cea708Decoder;
import com.oplus.tbl.exoplayer2.text.dvb.DvbDecoder;
import com.oplus.tbl.exoplayer2.text.pgs.PgsDecoder;
import com.oplus.tbl.exoplayer2.text.ssa.SsaDecoder;
import com.oplus.tbl.exoplayer2.text.subrip.SubripDecoder;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlDecoder;
import com.oplus.tbl.exoplayer2.text.tx3g.Tx3gDecoder;
import com.oplus.tbl.exoplayer2.text.webvtt.Mp4WebvttDecoder;
import com.oplus.tbl.exoplayer2.text.webvtt.WebvttDecoder;
import com.oplus.tbl.exoplayer2.util.MimeTypes;

/* loaded from: classes11.dex */
public interface SubtitleDecoderFactory {
    public static final SubtitleDecoderFactory DEFAULT = new SubtitleDecoderFactory() { // from class: com.oplus.tbl.exoplayer2.text.SubtitleDecoderFactory.1
        @Override // com.oplus.tbl.exoplayer2.text.SubtitleDecoderFactory
        public SubtitleDecoder createDecoder(Format format) {
            String str = format.sampleMimeType;
            if (str != null) {
                str.hashCode();
                char c = 65535;
                switch (str.hashCode()) {
                    case -1351681404:
                        if (str.equals("application/dvbsubs")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1248334819:
                        if (str.equals("application/pgs")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1026075066:
                        if (str.equals("application/x-mp4-vtt")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1004731885:
                        if (str.equals(MimeTypes.TEXT_SRT)) {
                            c = 3;
                            break;
                        }
                        break;
                    case -1004731873:
                        if (str.equals(MimeTypes.TEXT_FFSSA)) {
                            c = 4;
                            break;
                        }
                        break;
                    case -1004728940:
                        if (str.equals("text/vtt")) {
                            c = 5;
                            break;
                        }
                        break;
                    case -889109990:
                        if (str.equals(MimeTypes.TEXT_TX3G)) {
                            c = 6;
                            break;
                        }
                        break;
                    case -238408508:
                        if (str.equals(MimeTypes.TEXT_WEBVTT)) {
                            c = 7;
                            break;
                        }
                        break;
                    case 691401887:
                        if (str.equals("application/x-quicktime-tx3g")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case 822864842:
                        if (str.equals("text/x-ssa")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 930165504:
                        if (str.equals("application/x-mp4-cea-608")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 1566015601:
                        if (str.equals("application/cea-608")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 1566016562:
                        if (str.equals("application/cea-708")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 1668750253:
                        if (str.equals("application/x-subrip")) {
                            c = '\r';
                            break;
                        }
                        break;
                    case 1693976202:
                        if (str.equals("application/ttml+xml")) {
                            c = 14;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        return new DvbDecoder(format.initializationData);
                    case 1:
                        return new PgsDecoder();
                    case 2:
                        return new Mp4WebvttDecoder();
                    case 3:
                    case '\r':
                        return new SubripDecoder();
                    case 4:
                    case '\t':
                        return new SsaDecoder(format.initializationData);
                    case 5:
                    case 7:
                        return new WebvttDecoder();
                    case 6:
                    case '\b':
                        return new Tx3gDecoder(format.initializationData);
                    case '\n':
                    case 11:
                        return new Cea608Decoder(str, format.accessibilityChannel, Cea608Decoder.MIN_DATA_CHANNEL_TIMEOUT_MS);
                    case '\f':
                        return new Cea708Decoder(format.accessibilityChannel, format.initializationData);
                    case 14:
                        return new TtmlDecoder();
                }
            }
            throw new IllegalArgumentException(lda.b("Attempted to create decoder for unsupported MIME type: ", str));
        }

        @Override // com.oplus.tbl.exoplayer2.text.SubtitleDecoderFactory
        public boolean supportsFormat(Format format) {
            String str = format.sampleMimeType;
            if ("text/vtt".equals(str) || MimeTypes.TEXT_WEBVTT.equals(str) || "text/x-ssa".equals(str) || MimeTypes.TEXT_FFSSA.equals(str) || MimeTypes.TEXT_SRT.equals(str) || MimeTypes.TEXT_TX3G.equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str)) {
                return true;
            }
            return false;
        }
    };

    SubtitleDecoder createDecoder(Format format);

    boolean supportsFormat(Format format);
}
