package com.google.android.gms.internal.ads;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.util.Clock;
import com.google.common.net.HttpHeaders;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcfs extends zzcfp {
    public static final /* synthetic */ int zzd = 0;
    private static final Set zze = Collections.synchronizedSet(new HashSet());
    private static final DecimalFormat zzf = new DecimalFormat("#,###");
    private File zzg;
    private boolean zzh;

    public zzcfs(zzcee zzceeVar) {
        super(zzceeVar);
        File cacheDir = this.zza.getCacheDir();
        if (cacheDir == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(zzftv.zza(zzftu.zza(), cacheDir, "admobVideoStreams"));
        this.zzg = file;
        if (!file.isDirectory() && !this.zzg.mkdirs()) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not create preload cache directory at ".concat(String.valueOf(this.zzg.getAbsolutePath())));
            this.zzg = null;
        } else {
            if (this.zzg.setReadable(true, false) && this.zzg.setExecutable(true, false)) {
                return;
            }
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not set cache file permissions at ".concat(String.valueOf(this.zzg.getAbsolutePath())));
            this.zzg = null;
        }
    }

    private final File zza(File file) {
        return new File(zzftv.zza(zzftu.zza(), this.zzg, String.valueOf(file.getName()).concat(".done")));
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final void zzf() {
        this.zzh = true;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:169:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:170:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:173:0x040f  */
    /* JADX WARN: Instruction removed from duplicated block: B:169:0x03dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:170:0x03f3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcfp
    public final boolean zzt(final String str) {
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        int responseCode;
        String str6;
        boolean zDelete;
        FileOutputStream fileOutputStream = null;
        if (this.zzg == null) {
            zzg(str, null, "noCacheDir", null);
            return false;
        }
        do {
            File file = this.zzg;
            if (file == null) {
                i = 0;
            } else {
                i = 0;
                for (File file2 : file.listFiles()) {
                    if (!file2.getName().endsWith(".done")) {
                        i++;
                    }
                }
            }
            if (i <= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzu)).intValue()) {
                File file3 = new File(zzftv.zza(zzftu.zza(), this.zzg, com.google.android.gms.ads.internal.util.client.zzf.zzf(str)));
                File fileZza = zza(file3);
                if (file3.isFile() && fileZza.isFile()) {
                    int length = (int) file3.length();
                    com.google.android.gms.ads.internal.util.client.zzm.zze("Stream cache hit at ".concat(String.valueOf(str)));
                    zzh(str, file3.getAbsolutePath(), length);
                    return true;
                }
                String strValueOf = String.valueOf(this.zzg.getAbsolutePath());
                String strValueOf2 = String.valueOf(str);
                Set set = zze;
                String strConcat = strValueOf.concat(strValueOf2);
                synchronized (set) {
                    if (set.contains(strConcat)) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzj("Stream cache already in progress at " + str);
                        zzg(str, file3.getAbsolutePath(), "inProgress", null);
                        return false;
                    }
                    set.add(strConcat);
                    String str7 = "error";
                    try {
                        HttpURLConnection httpURLConnectionZzn = zzfuq.zza().zzn(new zzfup() { // from class: com.google.android.gms.internal.ads.zzcfr
                            @Override // com.google.android.gms.internal.ads.zzfup
                            public final URLConnection zza() throws IOException {
                                int i2 = zzcfs.zzd;
                                com.google.android.gms.ads.internal.zzu.zzw();
                                int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzz)).intValue();
                                URL url = new URL(str);
                                int i3 = 0;
                                while (true) {
                                    i3++;
                                    if (i3 > 20) {
                                        throw new IOException("Too many redirects (20)");
                                    }
                                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                                    uRLConnectionOpenConnection.setConnectTimeout(iIntValue);
                                    uRLConnectionOpenConnection.setReadTimeout(iIntValue);
                                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                                        throw new IOException("Invalid protocol.");
                                    }
                                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                    com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                                    zzlVar.zzc(httpURLConnection, null);
                                    httpURLConnection.setInstanceFollowRedirects(false);
                                    int responseCode2 = httpURLConnection.getResponseCode();
                                    zzlVar.zze(httpURLConnection, responseCode2);
                                    if (responseCode2 / 100 != 3) {
                                        return httpURLConnection;
                                    }
                                    String headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
                                    if (headerField == null) {
                                        throw new IOException("Missing Location header in redirect");
                                    }
                                    URL url2 = new URL(url, headerField);
                                    String protocol = url2.getProtocol();
                                    if (protocol == null) {
                                        throw new IOException("Protocol is null");
                                    }
                                    if (!protocol.equals(ProxyConfig.MATCH_HTTP) && !protocol.equals(ProxyConfig.MATCH_HTTPS)) {
                                        throw new IOException("Unsupported scheme: ".concat(protocol));
                                    }
                                    com.google.android.gms.ads.internal.util.client.zzm.zze("Redirecting to ".concat(headerField));
                                    httpURLConnection.disconnect();
                                    url = url2;
                                }
                            }
                        }, 265, -1);
                        if (!(httpURLConnectionZzn instanceof HttpURLConnection) || (responseCode = httpURLConnectionZzn.getResponseCode()) < 400) {
                            int contentLength = httpURLConnectionZzn.getContentLength();
                            if (contentLength < 0) {
                                com.google.android.gms.ads.internal.util.client.zzm.zzj("Stream cache aborted, missing content-length header at " + str);
                                zzg(str, file3.getAbsolutePath(), "contentLengthMissing", null);
                                set.remove(strConcat);
                                return false;
                            }
                            String str8 = zzf.format(contentLength);
                            int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzv)).intValue();
                            if (contentLength > iIntValue) {
                                com.google.android.gms.ads.internal.util.client.zzm.zzj("Content length " + str8 + " exceeds limit at " + str);
                                StringBuilder sb = new StringBuilder();
                                sb.append("File too big for full file cache. Size: ");
                                sb.append(str8);
                                zzg(str, file3.getAbsolutePath(), "sizeExceeded", sb.toString());
                                set.remove(strConcat);
                                return false;
                            }
                            com.google.android.gms.ads.internal.util.client.zzm.zze("Caching " + str8 + " bytes from " + str);
                            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(httpURLConnectionZzn.getInputStream());
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                            try {
                                FileChannel channel = fileOutputStream2.getChannel();
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                                Clock clockZzB = com.google.android.gms.ads.internal.zzu.zzB();
                                long jCurrentTimeMillis = clockZzB.currentTimeMillis();
                                com.google.android.gms.ads.internal.util.zzcb zzcbVar = new com.google.android.gms.ads.internal.util.zzcb(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzy)).longValue());
                                zzbeg zzbegVar = zzbep.zzx;
                                zzben zzbenVarZzc = com.google.android.gms.ads.internal.client.zzba.zzc();
                                long jLongValue = ((Long) zzbenVarZzc.zza(zzbegVar)).longValue();
                                int i2 = 0;
                                while (true) {
                                    int i3 = readableByteChannelNewChannel.read(byteBufferAllocate);
                                    if (i3 >= 0) {
                                        i2 += i3;
                                        try {
                                            try {
                                                if (i2 > iIntValue) {
                                                    String str9 = "File too big for full file cache. Size: " + Integer.toString(i2);
                                                    throw new IOException("stream cache file size limit exceeded");
                                                }
                                                try {
                                                    byteBufferAllocate.flip();
                                                    while (channel.write(byteBufferAllocate) > 0) {
                                                    }
                                                    byteBufferAllocate.clear();
                                                    if (clockZzB.currentTimeMillis() - jCurrentTimeMillis > 1000 * jLongValue) {
                                                        String str10 = "Timeout exceeded. Limit: " + Long.toString(jLongValue) + " sec";
                                                        throw new IOException("stream cache time limit exceeded");
                                                    }
                                                    ByteBuffer byteBuffer = byteBufferAllocate;
                                                    if (this.zzh) {
                                                        throw new IOException("abort requested");
                                                    }
                                                    if (zzcbVar.zzb()) {
                                                        str4 = str7;
                                                        try {
                                                            str5 = strConcat;
                                                            fileOutputStream2 = fileOutputStream2;
                                                            try {
                                                                try {
                                                                    com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcfj(this, str, file3.getAbsolutePath(), i2, contentLength, false));
                                                                } catch (IOException e) {
                                                                    e = e;
                                                                    str2 = str5;
                                                                    str7 = str4;
                                                                    fileOutputStream = fileOutputStream2;
                                                                    str3 = 0;
                                                                    if (e instanceof RuntimeException) {
                                                                        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "VideoStreamFullFileCache.preload");
                                                                    }
                                                                    fileOutputStream.close();
                                                                    if (this.zzh) {
                                                                        com.google.android.gms.ads.internal.util.client.zzm.zzi("Preload aborted for URL \"" + str + "\"");
                                                                    } else {
                                                                        com.google.android.gms.ads.internal.util.client.zzm.zzk("Preload failed for URL \"" + str + "\"", e);
                                                                    }
                                                                    if (file3.exists()) {
                                                                        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not delete partial cache file at ".concat(String.valueOf(file3.getAbsolutePath())));
                                                                    }
                                                                    zzg(str, file3.getAbsolutePath(), str7, str3);
                                                                    zze.remove(str2);
                                                                    return false;
                                                                }
                                                            } catch (RuntimeException e2) {
                                                                e = e2;
                                                                str2 = str5;
                                                                str7 = str4;
                                                                fileOutputStream = fileOutputStream2;
                                                                str3 = 0;
                                                                if (e instanceof RuntimeException) {
                                                                    com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "VideoStreamFullFileCache.preload");
                                                                }
                                                                fileOutputStream.close();
                                                                if (this.zzh) {
                                                                    com.google.android.gms.ads.internal.util.client.zzm.zzi("Preload aborted for URL \"" + str + "\"");
                                                                } else {
                                                                    com.google.android.gms.ads.internal.util.client.zzm.zzk("Preload failed for URL \"" + str + "\"", e);
                                                                }
                                                                if (file3.exists()) {
                                                                    com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not delete partial cache file at ".concat(String.valueOf(file3.getAbsolutePath())));
                                                                }
                                                                zzg(str, file3.getAbsolutePath(), str7, str3);
                                                                zze.remove(str2);
                                                                return false;
                                                            }
                                                        } catch (IOException e3) {
                                                            e = e3;
                                                            str2 = strConcat;
                                                            str7 = str4;
                                                            fileOutputStream = fileOutputStream2;
                                                            str3 = 0;
                                                            if (e instanceof RuntimeException) {
                                                                com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "VideoStreamFullFileCache.preload");
                                                            }
                                                            fileOutputStream.close();
                                                            if (this.zzh) {
                                                                com.google.android.gms.ads.internal.util.client.zzm.zzi("Preload aborted for URL \"" + str + "\"");
                                                            } else {
                                                                com.google.android.gms.ads.internal.util.client.zzm.zzk("Preload failed for URL \"" + str + "\"", e);
                                                            }
                                                            if (file3.exists()) {
                                                                com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not delete partial cache file at ".concat(String.valueOf(file3.getAbsolutePath())));
                                                            }
                                                            zzg(str, file3.getAbsolutePath(), str7, str3);
                                                            zze.remove(str2);
                                                            return false;
                                                        } catch (RuntimeException e4) {
                                                            e = e4;
                                                            str2 = strConcat;
                                                            str7 = str4;
                                                            fileOutputStream = fileOutputStream2;
                                                            str3 = 0;
                                                            if (e instanceof RuntimeException) {
                                                                com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "VideoStreamFullFileCache.preload");
                                                            }
                                                            fileOutputStream.close();
                                                            if (this.zzh) {
                                                                com.google.android.gms.ads.internal.util.client.zzm.zzi("Preload aborted for URL \"" + str + "\"");
                                                            } else {
                                                                com.google.android.gms.ads.internal.util.client.zzm.zzk("Preload failed for URL \"" + str + "\"", e);
                                                            }
                                                            if (file3.exists()) {
                                                                com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not delete partial cache file at ".concat(String.valueOf(file3.getAbsolutePath())));
                                                            }
                                                            zzg(str, file3.getAbsolutePath(), str7, str3);
                                                            zze.remove(str2);
                                                            return false;
                                                        }
                                                    } else {
                                                        fileOutputStream2 = fileOutputStream2;
                                                        str5 = strConcat;
                                                        str4 = str7;
                                                    }
                                                    byteBufferAllocate = byteBuffer;
                                                    readableByteChannelNewChannel = readableByteChannelNewChannel;
                                                    str7 = str4;
                                                    zzcbVar = zzcbVar;
                                                    strConcat = str5;
                                                    channel = channel;
                                                    fileOutputStream2 = fileOutputStream2;
                                                    iIntValue = iIntValue;
                                                    contentLength = contentLength;
                                                } catch (IOException | RuntimeException e5) {
                                                    e = e5;
                                                    str4 = str7;
                                                }
                                                str2 = strConcat;
                                            } catch (IOException | RuntimeException e6) {
                                                e = e6;
                                                str2 = str5;
                                            }
                                        } catch (IOException | RuntimeException e7) {
                                            e = e7;
                                            str3 = zzbenVarZzc;
                                            str2 = str5;
                                            fileOutputStream = fileOutputStream2;
                                        }
                                    } else {
                                        fileOutputStream2 = fileOutputStream2;
                                        str5 = strConcat;
                                        str4 = str7;
                                        fileOutputStream2.close();
                                        if (com.google.android.gms.ads.internal.util.zze.zzm(3)) {
                                            com.google.android.gms.ads.internal.util.client.zzm.zze("Preloaded " + zzf.format(i2) + " bytes from " + str);
                                        }
                                        file3.setReadable(true, false);
                                        if (fileZza.isFile()) {
                                            fileZza.setLastModified(System.currentTimeMillis());
                                        } else {
                                            try {
                                                fileZza.createNewFile();
                                            } catch (IOException unused) {
                                            }
                                        }
                                        zzh(str, file3.getAbsolutePath(), i2);
                                        str2 = str5;
                                        try {
                                            zze.remove(str2);
                                            return true;
                                        } catch (IOException e8) {
                                            e = e8;
                                        } catch (RuntimeException e9) {
                                            e = e9;
                                        }
                                    }
                                    str7 = str4;
                                    fileOutputStream = fileOutputStream2;
                                    str3 = 0;
                                }
                            } catch (IOException | RuntimeException e10) {
                                e = e10;
                                fileOutputStream2 = fileOutputStream2;
                                str2 = strConcat;
                                str4 = str7;
                            }
                        } else {
                            str7 = "badUrl";
                            try {
                                String str11 = "HTTP request failed. Code: " + Integer.toString(responseCode);
                                try {
                                    throw new IOException("HTTP status code " + responseCode + " at " + str);
                                } catch (IOException | RuntimeException e11) {
                                    e = e11;
                                    str6 = str11;
                                    str2 = strConcat;
                                    str3 = str6;
                                    if (e instanceof RuntimeException) {
                                        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "VideoStreamFullFileCache.preload");
                                    }
                                    fileOutputStream.close();
                                    if (this.zzh) {
                                        com.google.android.gms.ads.internal.util.client.zzm.zzi("Preload aborted for URL \"" + str + "\"");
                                    } else {
                                        com.google.android.gms.ads.internal.util.client.zzm.zzk("Preload failed for URL \"" + str + "\"", e);
                                    }
                                    if (file3.exists()) {
                                        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not delete partial cache file at ".concat(String.valueOf(file3.getAbsolutePath())));
                                    }
                                    zzg(str, file3.getAbsolutePath(), str7, str3);
                                    zze.remove(str2);
                                    return false;
                                }
                            } catch (IOException | RuntimeException e12) {
                                e = e12;
                                str6 = null;
                            }
                        }
                    } catch (IOException | RuntimeException e13) {
                        e = e13;
                        str2 = strConcat;
                        str7 = "error";
                        str3 = 0;
                        fileOutputStream = null;
                    }
                    if (e instanceof RuntimeException) {
                        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "VideoStreamFullFileCache.preload");
                    }
                    try {
                        fileOutputStream.close();
                    } catch (IOException | NullPointerException unused2) {
                    }
                    if (this.zzh) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzi("Preload aborted for URL \"" + str + "\"");
                    } else {
                        com.google.android.gms.ads.internal.util.client.zzm.zzk("Preload failed for URL \"" + str + "\"", e);
                    }
                    if (file3.exists() && !file3.delete()) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not delete partial cache file at ".concat(String.valueOf(file3.getAbsolutePath())));
                    }
                    zzg(str, file3.getAbsolutePath(), str7, str3);
                    zze.remove(str2);
                    return false;
                }
            }
            File file4 = this.zzg;
            if (file4 == null) {
                break;
            }
            long j = Long.MAX_VALUE;
            File file5 = null;
            for (File file6 : file4.listFiles()) {
                if (!file6.getName().endsWith(".done")) {
                    long jLastModified = file6.lastModified();
                    if (jLastModified < j) {
                        file5 = file6;
                        j = jLastModified;
                    }
                }
            }
            if (file5 != null) {
                zDelete = file5.delete();
                File fileZza2 = zza(file5);
                if (fileZza2.isFile()) {
                    zDelete &= fileZza2.delete();
                }
            } else {
                zDelete = false;
            }
        } while (zDelete);
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to expire stream cache");
        zzg(str, null, "expireFailed", null);
        return false;
    }
}
