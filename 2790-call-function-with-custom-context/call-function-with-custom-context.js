Function.prototype.callPolyfill = function(context, ...args) {
    const key = Symbol();
    context[key] = this;
    const res = context[key](...args);
    delete context[key];
    return res;
};