var compactObject = function(obj) {
    if (Array.isArray(obj)) {
        const res = [];
        for (let i = 0; i < obj.length; i++) {
            const val = compactObject(obj[i]);
            if (Boolean(val)) res.push(val);
        }
        return res;
    }
    if (obj !== null && typeof obj === "object") {
        const res = {};
        for (const key in obj) {
            const val = compactObject(obj[key]);
            if (Boolean(val)) res[key] = val;
        }
        return res;
    }
    return obj;
};