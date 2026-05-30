package com.astrocheck.PanweAstro;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    private final PanweAstroRepository repository;

    public DataLoader(PanweAstroRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {

            // 1. Aries
            repository.save(new PanweAstro(
                    "Aries", "မိဿရာသီ (Aries)", "Fire", "မီးဓါတ်", "♈", "Mar 21 - Apr 19",
                    "Bold and ambitious.", "ရဲရင့်ပြီး ရည်မှန်းချက်ကြီးမားသူများ ဖြစ်ကြသည်။ စိန်ခေါ်မှုများကို မကြောက်တမ်း ရင်ဆိုင်ရဲသည့် ခေါင်းဆောင်စိတ် ရှိသူများဖြစ်သည်။",
                    "The Fearless Trailblazer", "The Fearless Trailblazer",
                    "Unstoppable Ambition. You have the courage to say, \"I’ll do it,\" even when everyone else thinks it’s impossible. Full of energy, you naturally gravitate toward leadership and charting new paths.",
                    "Unstoppable Ambition. မဖြစ်နိုင်ဘူးလို့ အားလုံးက ထင်ထားတဲ့အရာကို \"ငါလုပ်ပြမယ်\" ဆိုပြီး စလုပ်ရဲတဲ့ သတ္တိမျိုးရှိတယ်။ Energy အပြည့်ရှိပြီး ရှေ့ဆောင်လမ်းပြရတာကို ဝါသနာပါတယ်။",
                    "Impulsive Competition. Patience isn't your strongest suit. If results aren't immediate, you can get discouraged or rush into decisions without a plan, leading to avoidable mistakes.",
                    "Impulsive Competition. စိတ်မရှည်တတ်တာက အဓိကပါပဲ။ ရလဒ်ကို ချက်ချင်းမမြင်ရရင် စိတ်ပျက်လွယ်ပြီး၊ တခါတရံမှာ စိတ်မြန်လက်မြန် ဆုံးဖြတ်တတ်မိတာမျိုးကြောင့် အစီအစဉ်မရှိပဲ ဇွတ်တိုးမိတတ်သလိုမျိုး ဖြစ်ပြီး အမှားတွေ လုပ်မိတတ်ပါတယ်။"
            ));

            // 2. Taurus
            repository.save(new PanweAstro(
                    "Taurus", "ပြိဿရာသီ (Taurus)", "Earth", "မြေဓါတ်", "♉", "Apr 20 - May 20",
                    "Reliable and patient.", "စိတ်ချရပြီး စိတ်ရှည်သည်းခံတတ်သူများ ဖြစ်သည်။ တည်ငြိမ်မှုကို နှစ်သက်ပြီး အလုပ်ကြိုးစားကြသည်။",
                    "The Grounded Soul", "The Grounded Soul",
                    "Reliable Resilience. You thrive in calm, stable environments and possess an incredibly firm spirit. People can always count on you to stand your ground.",
                    "Reliable Resilience. အေးချမ်းပြီး တည်ငြိမ်တဲ့ ပတ်ဝန်းကျင်မှာ အကောင်းဆုံး အလုပ်လုပ်နိုင်သလို၊ ခိုင်မာတဲ့ စိတ်ဓာတ်ရှိသူတွေပါ။",
                    "Resistant to Change. Stepping out of your comfort zone is a struggle. Sometimes, your \"stubbornness\" keeps you pushing in the wrong direction even when you know you’re mistaken.",
                    "Resistant to Change. မိမိရဲ့ Comfort Zone ထဲကနေ ရုန်းထွက်ဖို့ ခက်ခဲတတ်ကြပြီး၊ တစ်ခါတလေ ကိုယ်မှားနေတာတောင် ဇွတ်တိုးတက်တဲ့ \"ခေါင်းမာမှု\" က သူတို့ရဲ့ အားနည်းချက်ပါပဲ။"
            ));

            // 3. Gemini
            repository.save(new PanweAstro(
                    "Gemini", "မေထုန်ရာသီ (Gemini)", "Air", "လေဓါတ်", "♊", "May 21 - Jun 20",
                    "Curious and adaptable.", "စုစဥ်းစားတတ်ပြီး အခြေအနေအလိုက် လိုက်လျောညီထွေ နေတတ်သည်။ စကားပြောကောင်းပြီး ဗဟုသုတ ရှာမှီးရတာ ဝါသနာပါသူများဖြစ်သည်။",
                    "The Social Chameleon", "The Social Chameleon",
                    "Intellectual Versatility. You are a master at adapting to any situation or social circle. Your curiosity is boundless, making you a lifelong learner.",
                    "Intellectual Versatility. ဘယ်လိုနေရာမျိုးမှာမဆို လိုက်လျောညီထွေနေတတ်ပြီး၊အခြေအနေတိုင်းမှာလည်း အလိုက်သင့်နေတတ်တယ်။ စူးစမ်းသိလိုစိတ်လည်း ပြင်းပြကြပါတယ်။",
                    "Scattered Focus. With so many interests pulling you in different directions, you often struggle to commit to one thing, leading to a scattered mind and unfinished projects.",
                    "Scattered Focus. စိတ်ဝင်စားတဲ့အရာတွေ အရမ်းများလွန်းတဲ့ အခါမှာ တစ်ခုတည်းကိုပဲ ဦးတည်၊ အာရုံမစိုက်နိုင်ပဲ စိတ်ဂယောက်ဂယက် ဖြစ်တတ်တာဟာ သူတို့ရဲ့ အားနည်းချက်ပါ။"
            ));

            // 4. Cancer
            repository.save(new PanweAstro(
                    "Cancer", "ကရကဋ်ရာသီ (Cancer)", "Water", "ရေဓါတ်", "♋", "Jun 21 - Jul 22",
                    "Intuitive and caring.", "ပင်ကိုယ်သိစိတ် ထက်သန်ပြီး အခြားသူများအပေါ် ဂရုစိုက်တတ်သည်။ မိသားစုနှင့် ပတ်ဝန်းကျင်ကို တန်ဖိုးထားတတ်သူများ ဖြစ်သည်။",
                    "The Protective Guardian", "The Protective Guardian",
                    "Deep Intuition. You balance the emotional and physical worlds perfectly. Your psychic-like intuition and nurturing nature make you the #1 person people turn to for care and empathy.",
                    "Deep Intuition. စိတ်ခံစားမှုနဲ့ လက်တွေ့ကမ္ဘာကြားမှာ မျှတအောင် နေနိုင်ပြီး ထိုးထွင်းသိမြင်မှု (Psychic abilities) အားအကောင်းဆုံးသူတွေ ဖြစ်ပြီး၊ တခြားသူတွေကို ဂရုစိုက်တတ်တဲ့နေရာမှာ နံပါတ်တစ်ပါ။ သံယောဇဉ်ကြီးပြီး စာနာစိတ် အပြည့်ရှိပါတယ်။",
                    "Hyper-Protective. When you feel insecure, your self-preservation kicks in, and you might vanish from the social scene to hide in your \"shell.\" Your moods can also be highly unpredictable.",
                    "Hyper-Protective. ကိုယ့်ကိုယ်ကိုယ် ကာကွယ်ချင်စိတ် ပြင်းထန်လွန်းတဲ့အတွက် စိတ်မလုံခြုံတော့ဘူးလို့ ခံစားလာရရင် လူတွေရဲ့ရှေ့ကနေ ခဏတာ ပျောက်ကွယ်သွားတတ်ပါတယ်။ ခံစားလွယ်လွန်းတာကြောင့် စိတ်အတက်အကျလည်း အရမ်းမြန်ပါတယ်။"
            ));

            // 5. Leo
            repository.save(new PanweAstro(
                    "Leo", "သိဟ်ရာသီ (Leo)", "Fire", "မီးဓါတ်", "♌", "Jul 23 - Aug 22",
                    "Creative and passionate.", "တီထွင်ဖန်တီးနိုင်စွမ်းရှိပြီး စိတ်အားထက်သန်သူများ ဖြစ်သည်။ ယုံကြည်မှုအပြည့်ရှိပြီး အများအလယ်တွင် ထင်ပေါ်ကျော်ကြားလိုတတ်ကြသည်။",
                    "The Radiant Leader", "The Radiant Leader",
                    "Radiant Loyalty. You naturally command attention in a crowd. Beyond the spotlight, you are deeply passionate and fiercely loyal to those you love.",
                    "Radiant Loyalty. သဘာဝအတိုင်းကို လူအများကြားမှာ ထင်ပေါ်နေကြသူတွေ ဖြစ်ပြီးတော့၊ စိတ်အားထက်သန်ပြီး ချစ်ခင်ရသူတွေအပေါ် အလွန်သစ္စာရှိတဲ့ သူတွေ ဖြစ်ပါတယ်။",
                    "Attention Seeking. Your need for validation can sometimes turn into dramatic attention-seeking, making you a bit too self-centered in certain situations.",
                    "Attention Seeking. အမြဲတမ်း အများရဲ့ အာရုံစိုက်မှုကို လိုချင်ပြီး မိမိကိုယ်ကိုယ် ဗဟိုပြုလွန်းတဲ့ (Dramatic) စိတ်မျိုး ရှိနေတတ်ပါတယ်။"
            ));

            // 6. Virgo
            repository.save(new PanweAstro(
                    "Virgo", "ကန်ရာသီ (Virgo)", "Earth", "မြေဓါတ်", "♍", "Aug 23 - Sep 22",
                    "Practical and loyal.", "လက်တွေ့ဆန်ပြီး သစ္စာရှိသူများ ဖြစ်သည်။ စနစ်တကျ လုပ်ကိုင်တတ်ပြီး အသေးစိတ်ကအစ အလေးဂရုပြုတတ်ကြသည်။",
                    "The Logical Perfectionist", "The Logical Perfectionist",
                    "Logical Perfectionism. You approach life with a systematic and practical lens, ensuring no detail is missed. You are the ultimate problem-solver.",
                    "Logical Perfectionism. အသေးစိတ်ကအစ အမှားမခံပဲ စနစ်တကျနဲ့ လက်တွေ့ကျကျ ချဉ်းကပ်တတ်ပြီး၊ ပြဿနာတစ်ခုကို ဖြေရှင်းရမှာ အရမ်းကျွမ်းကျင်ပါတယ်။",
                    "Hyper-Critical. Your drive for perfection can lead to over-criticizing yourself and others, creating unnecessary stress when things aren't \"just right.\"",
                    "Hyper-Critical. အရာရာကို ပြည့်စုံချင်လွန်းတဲ့ (Perfectionist) စိတ်ကြောင့် မိမိကိုယ်ကိုယ်ရော အခြားသူတွေကိုပါ ဝေဖန်မှု လွန်ကဲတာမျိုးတွေ ဖြစ်တတ်ပါတယ်။"
            ));

            // 7. Libra
            repository.save(new PanweAstro(
                    "Libra", "တူရာသီ (Libra)", "Air", "လေဓါတ်", "♎", "Sep 23 - Oct 22",
                    "Diplomatic and fair.", "မျှတမှုကို လိုလားပြီး သံတမန်ဆန်ဆန် ပြေပြေလည်လည် နေတတ်သည်။ အလှအပနှင့် ငြိမ်းချမ်းမှုကို နှစ်သက်ကြသည်။",
                    "The Harmonic Diplomat", "The Harmonic Diplomat",
                    "Diplomatic Harmony. You value justice and balance above all. Your charm and social grace make you an expert at de-escalating conflicts and bringing people together.",
                    "Diplomatic Harmony. တရားမျှတမှုနဲ့ ဟန်ချက်ညီမှုတွေကို တန်ဖိုးထားတတ်ကြတယ်။ သဘောကောင်းပြီး လူမှုဆက်ဆံရေးမှာ ပြေပြစ်ကြသလို အငြင်းပွားမှုတွေမှာလည်း ညှိနှိုင်းပေးနိုင်သူတွေပါ။",
                    "Indecisive Fixation. Because you want to weigh every side fairly, you often find yourself paralyzed by indecision for long periods.",
                    "Indecisive Fixation. ဆုံးဖြတ်ချက် တစ်ခုခုချဖို့အတွက် အချိန်အကြာကြီး တွန့်ဆုတ်နေတတ်ပါတယ်။"
            ));

            // 8. Scorpio
            repository.save(new PanweAstro(
                    "Scorpio", "ဗြိစ္ဆာရာသီ (Scorpio)", "Water", "ရေဓါတ်", "♏", "Oct 23 - Nov 21",
                    "Brave and resourceful.", "ရဲရင့်ပြီး လျှို့ဝှက်နက်နဲသူများ ဖြစ်သည်။ စိတ်ဓာတ်ကြံ့ခိုင်ပြီး ကိုယ်ပိုင်ဆုံးဖြတ်ချက် ပြတ်သားကြသည်။",
                    "The Intense Truth-Seeker", "The Intense Truth-Seeker",
                    "Mysterious Courage. You are deep and inquisitive; once something sparks your interest, you dive to the bottom of it. Your high emotional energy allows you to face the darkest challenges bravely.",
                    "Mysterious Courage. လျှို့ဝှက်နက်နဲတတ်ကြပြီး၊ တစ်ခုခုကို စိတ်ဝင်စားပြီဆိုရင် အဆုံးထိ စူးစမ်းတတ်ကြသလို၊ စိတ်ပိုင်းဆိုင်ရာ စွမ်းအင် (Emotional energy) အလွန်မြင့်မားသူဖြစ်လို့ ခက်ခဲတဲ့ အခြေအနေတွေမှာလည်း ရဲရဲဝံ့ဝံ့ ကျော်ဖြတ်နိုင်ပါတယ်။",
                    "Intense Secrecy. You keep your thoughts so close to the chest that people often find you unreadable, leading to frequent misunderstandings.",
                    "Intense Secrecy. သူတို့ရဲ့ အတွေးတွေကို အပြင်ကို ထုတ်မပြတတ်ပဲ လျှို့ဝှက်လွန်းတာကြောင့် အများရဲ့ နားလည်မှုလွဲခြင်းကို ခံရတတ်ပါတယ်။"
            ));

            // 9. Sagittarius
            repository.save(new PanweAstro(
                    "Sagittarius", "ဓနုရာသီ (Sagittarius)", "Fire", "မီးဓါတ်", "♐", "Nov 22 - Dec 21",
                    "Generous and idealistic.", "သဘောထားပြည့်ဝပြီး လွတ်လပ်မှုကို မြတ်နိုးသူများ ဖြစ်သည်။ ခရီးသွားရခြင်းနှင့် အတွေးအခေါ်သစ်များကို စိတ်ဝင်စားကြသည်။",
                    "The Free-Spirited Explorer", "The Free-Spirited Explorer",
                    "Adventurous Wisdom. You are the eternal optimist who prizes freedom. You speak the truth boldly and live for the thrill of the next big adventure.",
                    "Adventurous Wisdom. အမြဲ အကောင်းမြင်တတ်ပြီး လွတ်လပ်မှုကို မြတ်နိုးသူတွေပါ။ အမှန်တရားကို ရဲရဲဝံ့ဝံ့ ပြောတတ်ပြီး ဘဝကို စွန့်စားမှုတွေနဲ့ ဖြတ်သန်းရတာကို ကြိုက်ပါတယ်။",
                    "Blunt Recklessness. Your extreme honesty can sometimes cross the line into being blunt, hurting others' feelings without meaning to.",
                    "Blunt Recklessness. အရမ်းပွင့်လင်းလွန်းတဲ့အတွက် တစ်ခါတစ်ရံမှာ အခြားသူတွေရဲ့ စိတ်ခံစားချက်တွေကို မငဲ့ကွက်ပဲ ထိုးနှက်တဲ့စကားတွေ ပြောမိတတ်ပါတယ်။"
            ));

            // 10. Capricorn
            repository.save(new PanweAstro(
                    "Capricorn", "မကာရရာသီ (Capricorn)", "Earth", "မြေဓါတ်", "♑", "Dec 22 - Jan 19",
                    "Disciplined and serious.", "စည်းကမ်းကြီးပြီး တည်ငြိမ်ရင့်ကျက်သူများ ဖြစ်သည်။ ရည်မှန်းချက်အတွက် ဇွဲလုံ့လဝီရိယရှိရှိ တစိုက်မတ်မတ် ကြိုးစားတတ်ကြသည်။",
                    "The Strategic Achiever", "The Strategic Achiever",
                    "Relentless Perseverance. With legendary patience and grit, you climb toward your goals steadily. You are highly responsible and a master of long-term planning.",
                    "Relentless Perseverance. Сိတ်ရှည်မှု၊ ဇွဲလုံ့လနဲ့ ပန်းတိုင်ရောက်အောင် တည်ငြိမ်စွာ တက်လှမ်းနိုင်တဲ့ အရည်အချင်းရှိပါတယ်။တာဝန်ယူမှု အပြည့်ရှိပြီး ရေရှည်အတွက် စနစ်တကျ အစီအစဉ်ဆွဲ လုပ်တတ်ပါတယ်။",
                    "Emotionally Cold. Your hyper-focus on success can make you feel distant from loved ones. You often struggle to express emotions, leading others to perceive you as cold or robotic.",
                    "Emotionally Cold. အောင်မြင်မှုနဲ့ အလုပ်ကိုသာ အာရုံစိုက်လွန်းတဲ့အတွက် ချစ်ခင်ရသူတွေနဲ့ စိတ်ပိုင်းဆိုင်ရာအရ ဝေးကွာသွားသလို ခံစားရစေနိုင်ပြီး၊ ခံစားချက်ကို ထုတ်မပြတတ်လို့ အေးစက်တဲ့သူလို့ အထင်ခံရတတ်ပါတယ်။"
            ));

            // 11. Aquarius
            repository.save(new PanweAstro(
                    "Aquarius", "ကုံရာသီ (Aquarius)", "Air", "လေဓါတ်", "♒", "Jan 20 - Feb 18",
                    "Progressive and original.", "ခေတ်ရှေးပြေးပြီး တစ်မူထူးခြားသော အတွေးအခေါ် ရှိသူများ ဖြစ်သည်။ အမှီအခိုကင်းကင်း နေတတ်ပြီး ပရဟိတစိတ် ရှိကြသည်။",
                    "The Visionary Rebel", "The Visionary Rebel",
                    "Innovative Visionary. You are a deep thinker who isn't afraid to be different. You care about humanity and love breaking traditional boundaries to create something new.",
                    "Innovative Visionary. အတွေးအခေါ် ဆန်းသစ်ပြီး ထူးခြားတဲ့သူတွေပါ။ လူသားချင်းစာနာစိတ် ရှိသလို၊ ရိုးရာဓလေ့ဘောင်တွေကို ကျော်ထွက်ပြီး အသစ်အသစ်တွေကို ဖန်တီးချင်သူတွေပါ။",
                    "Detached Rebel. You can be emotionally distant and fiercely independent to a fault, sometimes ignoring others' advice and acting solely on your own whims.",
                    "Detached Rebel. တစ်ခါတလေ လူအများနဲ့ ဝေးကွာနေတတ်ပြီး၊ ခံစားချက်ကို ဦးစားမပေးတာကြောင့် \"နားလည်ရခက်တဲ့သူ\" ဖြစ်နေတတ်ပါတယ်။ ဘယ်သူ့စကားမှ နားမထောင်ပဲ တကိုယ်ကောင်းဆန်မိတတ်တဲ့ အချိန်တွေလည်း ရှိပါတယ်။"
            ));

            // 12. Pisces
            repository.save(new PanweAstro(
                    "Pisces", "မိန်ရာသီ (Pisces)", "Water", "ရေဓါတ်", "♓", "Feb 19 - Mar 20",
                    "Compassionate and artistic.", "ကိုယ်ချင်းစာစိတ်ရှိပြီး အနုပညာဆန်သော သူများ ဖြစ်သည်။ စိတ်ကူးယဉ်ဆန်ပြီး၊ သူတစ်ပါးအပေါ် အားနာတတ်သည့် သူလည်း ဖြစ်သလို၊ အနစ်နာခံတတ်ကြသူများလည်း ဖြစ်သည်။",
                    "The Dreamy Healer", "The Dreamy Healer",
                    "Boundless Empathy. You feel the world deeply, often experiencing others' joys and pains as your own. Your artistic vision and gentle spirit make you a natural healer.",
                    "Boundless Empathy. အခြားသူတွေရဲ့အပေါ် စာနာနားလည်နိုင်စွမ်း မြင့်မားပြီး၊ အကောင်းမြင်စိတ် ရှိကြတဲ့သူတွေပါ။ အခြားသူတွေရဲ့ နာကျင်မှု၊ ပျော်ရွှင်မှု၊ ဝမ်းနည်းမှုတွေကို ကိုယ်တိုင်က ခံစားနေရသလို လိုက်ပြီး ခံစားပေးနိုင်တဲ့ သူတွေလည်း ဖြစ်ပါတယ်။ စိတ်ကူးယန်ဆန်ပြီး၊ အနုပညာနဲ့ ပတ်သက်ရင်လည်း ထူးခြားတဲ့ အမြင်ရှိသူတွေ ဖြစ်ကြပါတယ်။",
                    "Escapism. When reality gets too heavy, you tend to retreat into a fantasy world. Your inability to say \"no\" often makes you a target for those who might take advantage of your kindness.",
                    "Escapism. စိတ်ကူးယဉ် (Fantasy) နဲ့ လက်တွေ့ (Reality) ကြားမှာ ဝေခွဲမရဖြစ်နေတတ်ပြီး၊ စိတ်ဓာတ် အကျဘက် ရောက်နေတဲ့ အချိန်အများစုမှာ လက်တွေ့လောကကနေ ထွက်ပြေးပြီး စိတ်ကူးယဉ်ကမ္ဘာထဲမှာပဲ နေချင်တတ်ကြပါတယ်။ အားနာတတ်လွန်းတဲ့အတွက်လည်း တခြားသူတွေရဲ့ အသုံးချတာကိုလည်း ခံရတတ်ပါတယ်။"
            ));
        }
    }
}