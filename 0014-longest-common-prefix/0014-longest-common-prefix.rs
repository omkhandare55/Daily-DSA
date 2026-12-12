use std::cmp::Ordering;

impl Solution {
    pub fn longest_common_prefix(strs: Vec<String>) -> String {
        if strs.is_empty() {
            return String::new();
        }

        let mut strs = strs;
        strs.sort();

        let first = &strs[0];
        let last = &strs[strs.len() - 1];

        let mut s1 = String::new();
        for i in 0..first.len() {
            if first.as_bytes()[i] != last.as_bytes()[i] {
                return s1;
            }
            s1.push(first.as_bytes()[i] as char);
        }
        s1
    }
}   