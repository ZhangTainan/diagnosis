import axios from "./axios-instance";

export function list(page, size, keyword) {
  return axios.get("/student/list", {
    params: {
      page,
      size,
      keyword,
    },
  });
}

export function get(id, number) {
  return axios.get("/student/get", {
    params: {
      id,
      number,
    },
  });
}

export function add(data) {
  return axios.post("/student/add", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function update(data) {
  return axios.patch("/student/update", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function del(id) {
  return axios.delete("/student/delete", {
    params: {
      id,
    },
  });
}
