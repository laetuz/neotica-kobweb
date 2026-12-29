const MAX_STR = 256;

function safeStr(value) {
  if (typeof value !== "string") return "";
  return value.trim().slice(0, MAX_STR);
}

export async function onRequestPost(context) {
  try {
    const raw = await context.request.text();
    if (!raw || raw.length > 4096) {
      return new Response(null, { status: 204 });
    }
    const payload = JSON.parse(raw);
    const record = {
      type: "ai_referral_event",
      event: safeStr(payload.event),
      ai_source: safeStr(payload.ai_source),
      utm_source: safeStr(payload.utm_source),
      utm_medium: safeStr(payload.utm_medium),
      utm_campaign: safeStr(payload.utm_campaign),
      referrer: safeStr(payload.referrer),
      landing_path: safeStr(payload.landing_path),
      current_path: safeStr(payload.current_path),
      target: safeStr(payload.target),
      country: context.request.cf?.country || "",
      ts: new Date().toISOString(),
    };
    console.log(JSON.stringify(record));
  } catch {
    // Never fail client beacons
  }

  return new Response(null, {
    status: 204,
    headers: { "Cache-Control": "no-store" },
  });
}
