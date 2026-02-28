package com.githubcommitsapp.presentation.list

import com.githubcommitsapp.data.remote.model.response.GithubCommitDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

fun getTestCommitsList() = Gson().fromJson<List<GithubCommitDto>>(
    json,
    object : TypeToken<List<GithubCommitDto>>() {}.type
)

val json = """
    [
      {
        "sha": "4f98bb40bc751114c072ff411a0d9ee3a8f87b07",
        "node_id": "C_kwDOArmXAtoAKDRmOThiYjQwYmM3NTExMTRjMDcyZmY0MTFhMGQ5ZWUzYThmODdiMDc",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-17T09:03:05Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-17T09:21:11Z"
          },
          "message": "compat: Update forward compatibility horizon to 2025-08-17\n\nPiperOrigin-RevId: 796037667",
          "tree": {
            "sha": "038979b2848c2592b77ce05993a90d8c6810872b",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/038979b2848c2592b77ce05993a90d8c6810872b"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/4f98bb40bc751114c072ff411a0d9ee3a8f87b07",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/4f98bb40bc751114c072ff411a0d9ee3a8f87b07",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/4f98bb40bc751114c072ff411a0d9ee3a8f87b07",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/4f98bb40bc751114c072ff411a0d9ee3a8f87b07/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "aa6a62c3cba20c5024fade48a65b0e2591e72283",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/aa6a62c3cba20c5024fade48a65b0e2591e72283",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/aa6a62c3cba20c5024fade48a65b0e2591e72283"
          }
        ]
      },
      {
        "sha": "aa6a62c3cba20c5024fade48a65b0e2591e72283",
        "node_id": "C_kwDOArmXAtoAKGFhNmE2MmMzY2JhMjBjNTAyNGZhZGU0OGE2NWIwZTI1OTFlNzIyODM",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-17T09:02:56Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-17T09:10:43Z"
          },
          "message": "Update GraphDef version to 2322.\n\nPiperOrigin-RevId: 796037587",
          "tree": {
            "sha": "c3b33fb75dacafd1e8edb529702fb2c8a69dc812",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/c3b33fb75dacafd1e8edb529702fb2c8a69dc812"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/aa6a62c3cba20c5024fade48a65b0e2591e72283",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/aa6a62c3cba20c5024fade48a65b0e2591e72283",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/aa6a62c3cba20c5024fade48a65b0e2591e72283",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/aa6a62c3cba20c5024fade48a65b0e2591e72283/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "baba5128215058bd187b5e70338ed6ad5958b107",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/baba5128215058bd187b5e70338ed6ad5958b107",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/baba5128215058bd187b5e70338ed6ad5958b107"
          }
        ]
      },
      {
        "sha": "baba5128215058bd187b5e70338ed6ad5958b107",
        "node_id": "C_kwDOArmXAtoAKGJhYmE1MTI4MjE1MDU4YmQxODdiNWU3MDMzOGVkNmFkNTk1OGIxMDc",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-17T02:13:35Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-17T02:20:03Z"
          },
          "message": "Automated Code Change\n\nPiperOrigin-RevId: 795958757",
          "tree": {
            "sha": "b8b29605340c2dd65417fdd3be5acdd593fc17c3",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/b8b29605340c2dd65417fdd3be5acdd593fc17c3"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/baba5128215058bd187b5e70338ed6ad5958b107",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/baba5128215058bd187b5e70338ed6ad5958b107",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/baba5128215058bd187b5e70338ed6ad5958b107",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/baba5128215058bd187b5e70338ed6ad5958b107/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "50c3f9ab9b9546fc3e1876ebb157f0ca4e91608e",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/50c3f9ab9b9546fc3e1876ebb157f0ca4e91608e",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/50c3f9ab9b9546fc3e1876ebb157f0ca4e91608e"
          }
        ]
      },
      {
        "sha": "50c3f9ab9b9546fc3e1876ebb157f0ca4e91608e",
        "node_id": "C_kwDOArmXAtoAKDUwYzNmOWFiOWI5NTQ2ZmMzZTE4NzZlYmIxNTdmMGNhNGU5MTYwOGU",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T20:36:49Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T20:41:47Z"
          },
          "message": "Delete deprecated `tsl::FromAbslStatus`, `tsl::ToAbslStatus`, `tensorflow::FromAbslStatus`, `tensorflow::ToAbslStatus`\n\nPiperOrigin-RevId: 795900634",
          "tree": {
            "sha": "0b61dc586f02f3aac8f19d8130ce9842c0eba476",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/0b61dc586f02f3aac8f19d8130ce9842c0eba476"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/50c3f9ab9b9546fc3e1876ebb157f0ca4e91608e",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/50c3f9ab9b9546fc3e1876ebb157f0ca4e91608e",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/50c3f9ab9b9546fc3e1876ebb157f0ca4e91608e",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/50c3f9ab9b9546fc3e1876ebb157f0ca4e91608e/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "66805c2af4c7839642dcf7d9626a4e58cf093566",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/66805c2af4c7839642dcf7d9626a4e58cf093566",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/66805c2af4c7839642dcf7d9626a4e58cf093566"
          }
        ]
      },
      {
        "sha": "66805c2af4c7839642dcf7d9626a4e58cf093566",
        "node_id": "C_kwDOArmXAtoAKDY2ODA1YzJhZjRjNzgzOTY0MmRjZjdkOTYyNmE0ZTU4Y2YwOTM1NjY",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T16:25:35Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T16:33:30Z"
          },
          "message": "Internal change only.\n\nPiperOrigin-RevId: 795856504",
          "tree": {
            "sha": "702952dd42aef3dbfe54c9481d6689dcdeb5c1c0",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/702952dd42aef3dbfe54c9481d6689dcdeb5c1c0"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/66805c2af4c7839642dcf7d9626a4e58cf093566",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/66805c2af4c7839642dcf7d9626a4e58cf093566",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/66805c2af4c7839642dcf7d9626a4e58cf093566",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/66805c2af4c7839642dcf7d9626a4e58cf093566/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "c01f7d75bb70eacfdd82d3807ab66cf2bb326301",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c01f7d75bb70eacfdd82d3807ab66cf2bb326301",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/c01f7d75bb70eacfdd82d3807ab66cf2bb326301"
          }
        ]
      },
      {
        "sha": "c01f7d75bb70eacfdd82d3807ab66cf2bb326301",
        "node_id": "C_kwDOArmXAtoAKGMwMWY3ZDc1YmI3MGVhY2ZkZDgyZDM4MDdhYjY2Y2YyYmIzMjYzMDE",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T14:41:51Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T14:45:58Z"
          },
          "message": "Remove redundant simplification of indexing_map.\n\nPiperOrigin-RevId: 795839055",
          "tree": {
            "sha": "cd1d8712fc2d532848078d343e85d1809cfb3f30",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/cd1d8712fc2d532848078d343e85d1809cfb3f30"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/c01f7d75bb70eacfdd82d3807ab66cf2bb326301",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c01f7d75bb70eacfdd82d3807ab66cf2bb326301",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/c01f7d75bb70eacfdd82d3807ab66cf2bb326301",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c01f7d75bb70eacfdd82d3807ab66cf2bb326301/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "aa86f3ea224822095b18145e8e730ac5af6f523c",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/aa86f3ea224822095b18145e8e730ac5af6f523c",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/aa86f3ea224822095b18145e8e730ac5af6f523c"
          }
        ]
      },
      {
        "sha": "aa86f3ea224822095b18145e8e730ac5af6f523c",
        "node_id": "C_kwDOArmXAtoAKGFhODZmM2VhMjI0ODIyMDk1YjE4MTQ1ZThlNzMwYWM1YWY2ZjUyM2M",
        "commit": {
          "author": {
            "name": "Ilya Tikhonovskiy",
            "email": "loislo@google.com",
            "date": "2025-08-16T10:54:40Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T11:01:08Z"
          },
          "message": "[XLA:GPU] Add ScaledDotRewriter to the GPU compiler.\n\nThis pass rewrites `scaled-dot` HLO instructions into a sequence of `convert`, `broadcast`, `multiply`, and `dot` operations. The `scaled-dot` operands and scales are first converted to BF16. The scales are then broadcast and reshaped to match the operand shapes. Finally, element-wise multiplications are performed between operands and their respective scales, and the results are used as inputs to a standard `dot` instruction.\n\nWe run it unconditionally because we don't have any support for the scaled-dot on the codegen side.\n\nPiperOrigin-RevId: 795800493",
          "tree": {
            "sha": "1a94172b9f56704c5398579a240c77d98c6b46cc",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/1a94172b9f56704c5398579a240c77d98c6b46cc"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/aa86f3ea224822095b18145e8e730ac5af6f523c",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/aa86f3ea224822095b18145e8e730ac5af6f523c",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/aa86f3ea224822095b18145e8e730ac5af6f523c",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/aa86f3ea224822095b18145e8e730ac5af6f523c/comments",
        "author": {
          "login": "loislo",
          "id": 1189157,
          "node_id": "MDQ6VXNlcjExODkxNTc=",
          "avatar_url": "https://avatars.githubusercontent.com/u/1189157?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/loislo",
          "html_url": "https://github.com/loislo",
          "followers_url": "https://api.github.com/users/loislo/followers",
          "following_url": "https://api.github.com/users/loislo/following{/other_user}",
          "gists_url": "https://api.github.com/users/loislo/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/loislo/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/loislo/subscriptions",
          "organizations_url": "https://api.github.com/users/loislo/orgs",
          "repos_url": "https://api.github.com/users/loislo/repos",
          "events_url": "https://api.github.com/users/loislo/events{/privacy}",
          "received_events_url": "https://api.github.com/users/loislo/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "5446996d7d30f521bf73147044b361d8dc436868",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/5446996d7d30f521bf73147044b361d8dc436868",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/5446996d7d30f521bf73147044b361d8dc436868"
          }
        ]
      },
      {
        "sha": "5446996d7d30f521bf73147044b361d8dc436868",
        "node_id": "C_kwDOArmXAtoAKDU0NDY5OTZkN2QzMGY1MjFiZjczMTQ3MDQ0YjM2MWQ4ZGM0MzY4Njg",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T09:39:13Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T09:47:23Z"
          },
          "message": "compat: Update forward compatibility horizon to 2025-08-16\n\nPiperOrigin-RevId: 795787496",
          "tree": {
            "sha": "4116e2f2103d421d777b9be4ede30b8044647231",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/4116e2f2103d421d777b9be4ede30b8044647231"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/5446996d7d30f521bf73147044b361d8dc436868",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/5446996d7d30f521bf73147044b361d8dc436868",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/5446996d7d30f521bf73147044b361d8dc436868",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/5446996d7d30f521bf73147044b361d8dc436868/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "5f0d8ea33330bee2bedea6785dcba058153f676e",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/5f0d8ea33330bee2bedea6785dcba058153f676e",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/5f0d8ea33330bee2bedea6785dcba058153f676e"
          }
        ]
      },
      {
        "sha": "5f0d8ea33330bee2bedea6785dcba058153f676e",
        "node_id": "C_kwDOArmXAtoAKDVmMGQ4ZWEzMzMzMGJlZTJiZWRlYTY3ODVkY2JhMDU4MTUzZjY3NmU",
        "commit": {
          "author": {
            "name": "Allan Renucci",
            "email": "allanrenucci@google.com",
            "date": "2025-08-16T09:32:39Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T09:37:32Z"
          },
          "message": "[NFC] Fix visibility issue.\n\nPiperOrigin-RevId: 795785519",
          "tree": {
            "sha": "c0fc6a22d694f624571b3ac816d200b00b9462fc",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/c0fc6a22d694f624571b3ac816d200b00b9462fc"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/5f0d8ea33330bee2bedea6785dcba058153f676e",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/5f0d8ea33330bee2bedea6785dcba058153f676e",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/5f0d8ea33330bee2bedea6785dcba058153f676e",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/5f0d8ea33330bee2bedea6785dcba058153f676e/comments",
        "author": {
          "login": "allanrenucci",
          "id": 4996324,
          "node_id": "MDQ6VXNlcjQ5OTYzMjQ=",
          "avatar_url": "https://avatars.githubusercontent.com/u/4996324?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/allanrenucci",
          "html_url": "https://github.com/allanrenucci",
          "followers_url": "https://api.github.com/users/allanrenucci/followers",
          "following_url": "https://api.github.com/users/allanrenucci/following{/other_user}",
          "gists_url": "https://api.github.com/users/allanrenucci/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/allanrenucci/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/allanrenucci/subscriptions",
          "organizations_url": "https://api.github.com/users/allanrenucci/orgs",
          "repos_url": "https://api.github.com/users/allanrenucci/repos",
          "events_url": "https://api.github.com/users/allanrenucci/events{/privacy}",
          "received_events_url": "https://api.github.com/users/allanrenucci/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "fec4a8601a0a128ba8372bb56c3401ac108908e5",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/fec4a8601a0a128ba8372bb56c3401ac108908e5",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/fec4a8601a0a128ba8372bb56c3401ac108908e5"
          }
        ]
      },
      {
        "sha": "fec4a8601a0a128ba8372bb56c3401ac108908e5",
        "node_id": "C_kwDOArmXAtoAKGZlYzRhODYwMWEwYTEyOGJhODM3MmJiNTZjMzQwMWFjMTA4OTA4ZTU",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T09:02:51Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T09:08:50Z"
          },
          "message": "Update GraphDef version to 2321.\n\nPiperOrigin-RevId: 795779111",
          "tree": {
            "sha": "5a222ad030c6c99e530838dfe93c7f5a465e1500",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/5a222ad030c6c99e530838dfe93c7f5a465e1500"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/fec4a8601a0a128ba8372bb56c3401ac108908e5",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/fec4a8601a0a128ba8372bb56c3401ac108908e5",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/fec4a8601a0a128ba8372bb56c3401ac108908e5",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/fec4a8601a0a128ba8372bb56c3401ac108908e5/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "3a146348b0c5d5505f37b91c3669f0c991762823",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/3a146348b0c5d5505f37b91c3669f0c991762823",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/3a146348b0c5d5505f37b91c3669f0c991762823"
          }
        ]
      },
      {
        "sha": "3a146348b0c5d5505f37b91c3669f0c991762823",
        "node_id": "C_kwDOArmXAtoAKDNhMTQ2MzQ4YjBjNWQ1NTA1ZjM3YjkxYzM2NjlmMGM5OTE3NjI4MjM",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T04:39:25Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T04:46:01Z"
          },
          "message": "Automated Code Change\n\nPiperOrigin-RevId: 795725737",
          "tree": {
            "sha": "806002f307ea92a239c3eb6d624ba0368ef3d2ee",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/806002f307ea92a239c3eb6d624ba0368ef3d2ee"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/3a146348b0c5d5505f37b91c3669f0c991762823",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/3a146348b0c5d5505f37b91c3669f0c991762823",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/3a146348b0c5d5505f37b91c3669f0c991762823",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/3a146348b0c5d5505f37b91c3669f0c991762823/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "23d6c463e5340b4b9b42733774763483d33e73b1",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/23d6c463e5340b4b9b42733774763483d33e73b1",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/23d6c463e5340b4b9b42733774763483d33e73b1"
          }
        ]
      },
      {
        "sha": "23d6c463e5340b4b9b42733774763483d33e73b1",
        "node_id": "C_kwDOArmXAtoAKDIzZDZjNDYzZTUzNDBiNGI5YjQyNzMzNzc0NzYzNDgzZDMzZTczYjE",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T03:57:40Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T04:03:40Z"
          },
          "message": "Add `HloConstantInstruction::DropLiteral` to allow dropping large literals from existing `constant` instructions.\n\nPiperOrigin-RevId: 795717229",
          "tree": {
            "sha": "c4c1e9ed199178864f37be9d6ecd7a39b12eaf0b",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/c4c1e9ed199178864f37be9d6ecd7a39b12eaf0b"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/23d6c463e5340b4b9b42733774763483d33e73b1",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/23d6c463e5340b4b9b42733774763483d33e73b1",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/23d6c463e5340b4b9b42733774763483d33e73b1",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/23d6c463e5340b4b9b42733774763483d33e73b1/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "c26ef43f42ee192660e34e1224c2caf4fad336fd",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c26ef43f42ee192660e34e1224c2caf4fad336fd",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/c26ef43f42ee192660e34e1224c2caf4fad336fd"
          }
        ]
      },
      {
        "sha": "c26ef43f42ee192660e34e1224c2caf4fad336fd",
        "node_id": "C_kwDOArmXAtoAKGMyNmVmNDNmNDJlZTE5MjY2MGUzNGUxMjI0YzJjYWY0ZmFkMzM2ZmQ",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T02:47:08Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T02:51:03Z"
          },
          "message": "Handle the API change of cuGraphAddNode in CUDA 13.\n\nSee the details in https://github.com/openxla/xla/pull/30179.\n\nPiperOrigin-RevId: 795701333",
          "tree": {
            "sha": "03ca3bf7931448a84c4cc8ba140371497ebba033",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/03ca3bf7931448a84c4cc8ba140371497ebba033"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/c26ef43f42ee192660e34e1224c2caf4fad336fd",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c26ef43f42ee192660e34e1224c2caf4fad336fd",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/c26ef43f42ee192660e34e1224c2caf4fad336fd",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c26ef43f42ee192660e34e1224c2caf4fad336fd/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "3dbfe22a2af6c8f4ea14191d3a7e0317d590b475",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/3dbfe22a2af6c8f4ea14191d3a7e0317d590b475",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/3dbfe22a2af6c8f4ea14191d3a7e0317d590b475"
          }
        ]
      },
      {
        "sha": "3dbfe22a2af6c8f4ea14191d3a7e0317d590b475",
        "node_id": "C_kwDOArmXAtoAKDNkYmZlMjJhMmFmNmM4ZjRlYTE0MTkxZDNhN2UwMzE3ZDU5MGI0NzU",
        "commit": {
          "author": {
            "name": "Jian Cai",
            "email": "jiancai@google.com",
            "date": "2025-08-16T01:06:59Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T01:18:17Z"
          },
          "message": "[XLA][Numerics][HLO Value Tracking] Creates recovery computation for sharded HLO value with original value\n\nThis calls  PartitionedHlo::Replicate() to build the recovery computation.\n\nPiperOrigin-RevId: 795680659",
          "tree": {
            "sha": "4aca89b05ebb52dd0619e03dab4613e2923d7b01",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/4aca89b05ebb52dd0619e03dab4613e2923d7b01"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/3dbfe22a2af6c8f4ea14191d3a7e0317d590b475",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/3dbfe22a2af6c8f4ea14191d3a7e0317d590b475",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/3dbfe22a2af6c8f4ea14191d3a7e0317d590b475",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/3dbfe22a2af6c8f4ea14191d3a7e0317d590b475/comments",
        "author": {
          "login": "jcai19",
          "id": 9022802,
          "node_id": "MDQ6VXNlcjkwMjI4MDI=",
          "avatar_url": "https://avatars.githubusercontent.com/u/9022802?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/jcai19",
          "html_url": "https://github.com/jcai19",
          "followers_url": "https://api.github.com/users/jcai19/followers",
          "following_url": "https://api.github.com/users/jcai19/following{/other_user}",
          "gists_url": "https://api.github.com/users/jcai19/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/jcai19/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/jcai19/subscriptions",
          "organizations_url": "https://api.github.com/users/jcai19/orgs",
          "repos_url": "https://api.github.com/users/jcai19/repos",
          "events_url": "https://api.github.com/users/jcai19/events{/privacy}",
          "received_events_url": "https://api.github.com/users/jcai19/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "639f57a0eeffde3832c59687b5cd5e2e4127d10d",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/639f57a0eeffde3832c59687b5cd5e2e4127d10d",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/639f57a0eeffde3832c59687b5cd5e2e4127d10d"
          }
        ]
      },
      {
        "sha": "639f57a0eeffde3832c59687b5cd5e2e4127d10d",
        "node_id": "C_kwDOArmXAtoAKDYzOWY1N2EwZWVmZmRlMzgzMmM1OTY4N2I1Y2Q1ZTJlNDEyN2QxMGQ",
        "commit": {
          "author": {
            "name": "Zixuan Jiang",
            "email": "zixuanjiang@google.com",
            "date": "2025-08-16T01:03:30Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T01:08:57Z"
          },
          "message": "Remove `Export Named Computations Pass` in `Round Trip Export Pipeline`.\n\nJAX does not generate `sdy.named_computation`. StableHlo export still needs to export the named computations.\n\nPiperOrigin-RevId: 795679844",
          "tree": {
            "sha": "493f606bbabb1d1b8d5456f410a8e77796faa93e",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/493f606bbabb1d1b8d5456f410a8e77796faa93e"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/639f57a0eeffde3832c59687b5cd5e2e4127d10d",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/639f57a0eeffde3832c59687b5cd5e2e4127d10d",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/639f57a0eeffde3832c59687b5cd5e2e4127d10d",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/639f57a0eeffde3832c59687b5cd5e2e4127d10d/comments",
        "author": {
          "login": "ZixuanJiang",
          "id": 34562278,
          "node_id": "MDQ6VXNlcjM0NTYyMjc4",
          "avatar_url": "https://avatars.githubusercontent.com/u/34562278?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/ZixuanJiang",
          "html_url": "https://github.com/ZixuanJiang",
          "followers_url": "https://api.github.com/users/ZixuanJiang/followers",
          "following_url": "https://api.github.com/users/ZixuanJiang/following{/other_user}",
          "gists_url": "https://api.github.com/users/ZixuanJiang/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/ZixuanJiang/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/ZixuanJiang/subscriptions",
          "organizations_url": "https://api.github.com/users/ZixuanJiang/orgs",
          "repos_url": "https://api.github.com/users/ZixuanJiang/repos",
          "events_url": "https://api.github.com/users/ZixuanJiang/events{/privacy}",
          "received_events_url": "https://api.github.com/users/ZixuanJiang/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "93c77314b7e152b586627d2953a4000405ab541e",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/93c77314b7e152b586627d2953a4000405ab541e",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/93c77314b7e152b586627d2953a4000405ab541e"
          }
        ]
      },
      {
        "sha": "93c77314b7e152b586627d2953a4000405ab541e",
        "node_id": "C_kwDOArmXAtoAKDkzYzc3MzE0YjdlMTUyYjU4NjYyN2QyOTUzYTQwMDA0MDVhYjU0MWU",
        "commit": {
          "author": {
            "name": "Parker Schuh",
            "email": "parkers@google.com",
            "date": "2025-08-16T00:44:41Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-16T00:51:21Z"
          },
          "message": "Change PjRtStreamExecutorRawBuffer to implement the CommonPjRtRawBuffer API.\n\nPiperOrigin-RevId: 795675419",
          "tree": {
            "sha": "554b7d55f79995df7b488b673e256f09766713d8",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/554b7d55f79995df7b488b673e256f09766713d8"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/93c77314b7e152b586627d2953a4000405ab541e",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/93c77314b7e152b586627d2953a4000405ab541e",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/93c77314b7e152b586627d2953a4000405ab541e",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/93c77314b7e152b586627d2953a4000405ab541e/comments",
        "author": {
          "login": "pschuh",
          "id": 1563178,
          "node_id": "MDQ6VXNlcjE1NjMxNzg=",
          "avatar_url": "https://avatars.githubusercontent.com/u/1563178?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/pschuh",
          "html_url": "https://github.com/pschuh",
          "followers_url": "https://api.github.com/users/pschuh/followers",
          "following_url": "https://api.github.com/users/pschuh/following{/other_user}",
          "gists_url": "https://api.github.com/users/pschuh/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/pschuh/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/pschuh/subscriptions",
          "organizations_url": "https://api.github.com/users/pschuh/orgs",
          "repos_url": "https://api.github.com/users/pschuh/repos",
          "events_url": "https://api.github.com/users/pschuh/events{/privacy}",
          "received_events_url": "https://api.github.com/users/pschuh/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "e15c06847094583de57dff476d035a4927147f46",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/e15c06847094583de57dff476d035a4927147f46",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/e15c06847094583de57dff476d035a4927147f46"
          }
        ]
      },
      {
        "sha": "e15c06847094583de57dff476d035a4927147f46",
        "node_id": "C_kwDOArmXAtoAKGUxNWMwNjg0NzA5NDU4M2RlNTdkZmY0NzZkMDM1YTQ5MjcxNDdmNDY",
        "commit": {
          "author": {
            "name": "Mehrdad Khani",
            "email": "mehrdadk@google.com",
            "date": "2025-08-15T23:35:36Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T23:41:29Z"
          },
          "message": "[XLA:TPU] Forward fix for cl/795391660 breaking xla.gpu_amd.amd_any.opt. Link internal plugings only if not in cuda or rocm. It also links related rocm dependencies.\n\nPiperOrigin-RevId: 795656881",
          "tree": {
            "sha": "c8262fdd573fbb5b3ea9efab9fc2a4f5b3d0b2b5",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/c8262fdd573fbb5b3ea9efab9fc2a4f5b3d0b2b5"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/e15c06847094583de57dff476d035a4927147f46",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/e15c06847094583de57dff476d035a4927147f46",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/e15c06847094583de57dff476d035a4927147f46",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/e15c06847094583de57dff476d035a4927147f46/comments",
        "author": {
          "login": "mehrdadkhani",
          "id": 22741718,
          "node_id": "MDQ6VXNlcjIyNzQxNzE4",
          "avatar_url": "https://avatars.githubusercontent.com/u/22741718?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/mehrdadkhani",
          "html_url": "https://github.com/mehrdadkhani",
          "followers_url": "https://api.github.com/users/mehrdadkhani/followers",
          "following_url": "https://api.github.com/users/mehrdadkhani/following{/other_user}",
          "gists_url": "https://api.github.com/users/mehrdadkhani/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/mehrdadkhani/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/mehrdadkhani/subscriptions",
          "organizations_url": "https://api.github.com/users/mehrdadkhani/orgs",
          "repos_url": "https://api.github.com/users/mehrdadkhani/repos",
          "events_url": "https://api.github.com/users/mehrdadkhani/events{/privacy}",
          "received_events_url": "https://api.github.com/users/mehrdadkhani/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "332c434413de6f315bc790871e77fe5a8b2b7ae9",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/332c434413de6f315bc790871e77fe5a8b2b7ae9",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/332c434413de6f315bc790871e77fe5a8b2b7ae9"
          }
        ]
      },
      {
        "sha": "332c434413de6f315bc790871e77fe5a8b2b7ae9",
        "node_id": "C_kwDOArmXAtoAKDMzMmM0MzQ0MTNkZTZmMzE1YmM3OTA4NzFlNzdmZTVhOGIyYjdhZTk",
        "commit": {
          "author": {
            "name": "Eugene Zhulenev",
            "email": "ezhulenev@google.com",
            "date": "2025-08-15T23:05:31Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T23:12:39Z"
          },
          "message": "[xla:host_offloading] Share intra op thread pool between all host offloading executables in the process\n\nPiperOrigin-RevId: 795646552",
          "tree": {
            "sha": "43a281611dfc0b8331e42ef755c1560d785a352d",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/43a281611dfc0b8331e42ef755c1560d785a352d"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/332c434413de6f315bc790871e77fe5a8b2b7ae9",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/332c434413de6f315bc790871e77fe5a8b2b7ae9",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/332c434413de6f315bc790871e77fe5a8b2b7ae9",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/332c434413de6f315bc790871e77fe5a8b2b7ae9/comments",
        "author": {
          "login": "ezhulenev",
          "id": 1174378,
          "node_id": "MDQ6VXNlcjExNzQzNzg=",
          "avatar_url": "https://avatars.githubusercontent.com/u/1174378?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/ezhulenev",
          "html_url": "https://github.com/ezhulenev",
          "followers_url": "https://api.github.com/users/ezhulenev/followers",
          "following_url": "https://api.github.com/users/ezhulenev/following{/other_user}",
          "gists_url": "https://api.github.com/users/ezhulenev/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/ezhulenev/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/ezhulenev/subscriptions",
          "organizations_url": "https://api.github.com/users/ezhulenev/orgs",
          "repos_url": "https://api.github.com/users/ezhulenev/repos",
          "events_url": "https://api.github.com/users/ezhulenev/events{/privacy}",
          "received_events_url": "https://api.github.com/users/ezhulenev/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "64bb1d487fd0419f3c8be5617efa50af5e23e30a",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/64bb1d487fd0419f3c8be5617efa50af5e23e30a",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/64bb1d487fd0419f3c8be5617efa50af5e23e30a"
          }
        ]
      },
      {
        "sha": "64bb1d487fd0419f3c8be5617efa50af5e23e30a",
        "node_id": "C_kwDOArmXAtoAKDY0YmIxZDQ4N2ZkMDQxOWYzYzhiZTU2MTdlZmE1MGFmNWUyM2UzMGE",
        "commit": {
          "author": {
            "name": "Parker Schuh",
            "email": "parkers@google.com",
            "date": "2025-08-15T21:28:42Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T21:39:47Z"
          },
          "message": "Fixing blocking windows presubmit:\n\nlld-link: error: undefined symbol: ?DieBecauseEmptyValue@internal_value_or_die@gtl@tsl@@YAXPEBDHPEBVStatus@lts_20250512@absl@@@Z\n>>> referenced by value_inference.lib(value_inference.obj):(?IsInstructionOverLimit@PostorderDFSVisitor@?A0x6FDF0EF1@xla@@QEAA_NPEBVHloInstructionProto@2@AEBUInferenceContext@?A0x6FDF0EF1@2@@Z)\nPiperOrigin-RevId: 795613391",
          "tree": {
            "sha": "75bfffaa6861eb02a5e713052af3ad6e7deea865",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/75bfffaa6861eb02a5e713052af3ad6e7deea865"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/64bb1d487fd0419f3c8be5617efa50af5e23e30a",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/64bb1d487fd0419f3c8be5617efa50af5e23e30a",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/64bb1d487fd0419f3c8be5617efa50af5e23e30a",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/64bb1d487fd0419f3c8be5617efa50af5e23e30a/comments",
        "author": {
          "login": "pschuh",
          "id": 1563178,
          "node_id": "MDQ6VXNlcjE1NjMxNzg=",
          "avatar_url": "https://avatars.githubusercontent.com/u/1563178?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/pschuh",
          "html_url": "https://github.com/pschuh",
          "followers_url": "https://api.github.com/users/pschuh/followers",
          "following_url": "https://api.github.com/users/pschuh/following{/other_user}",
          "gists_url": "https://api.github.com/users/pschuh/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/pschuh/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/pschuh/subscriptions",
          "organizations_url": "https://api.github.com/users/pschuh/orgs",
          "repos_url": "https://api.github.com/users/pschuh/repos",
          "events_url": "https://api.github.com/users/pschuh/events{/privacy}",
          "received_events_url": "https://api.github.com/users/pschuh/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "b620437c768fd88dcd6a90d45577c0b2ea084be1",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/b620437c768fd88dcd6a90d45577c0b2ea084be1",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/b620437c768fd88dcd6a90d45577c0b2ea084be1"
          }
        ]
      },
      {
        "sha": "b620437c768fd88dcd6a90d45577c0b2ea084be1",
        "node_id": "C_kwDOArmXAtoAKGI2MjA0MzdjNzY4ZmQ4OGRjZDZhOTBkNDU1NzdjMGIyZWEwODRiZTE",
        "commit": {
          "author": {
            "name": "Zixuan Jiang",
            "email": "zixuanjiang@google.com",
            "date": "2025-08-15T21:13:33Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T21:18:28Z"
          },
          "message": "Update sdy_round_trip_import_pipeline test cases.\n1. Remove `-xla-sdy-import-constants` since it is already contained in `-xla-sdy-round-trip-import-pipeline`.\n2. Remove redundant test cases in `sdy_round_trip_import_pipeline_import_only_uninlineable_func_calls_false.mlir` since they do not contain `call` operations.\n3. Update `non_flat_call_graph_all_inlineable` to `mixed_inlineable_and_non_inlineable`.\n\nPiperOrigin-RevId: 795607364",
          "tree": {
            "sha": "5726981f583475e5059e0a5a4a55d0f7d3c8f14b",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/5726981f583475e5059e0a5a4a55d0f7d3c8f14b"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/b620437c768fd88dcd6a90d45577c0b2ea084be1",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/b620437c768fd88dcd6a90d45577c0b2ea084be1",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/b620437c768fd88dcd6a90d45577c0b2ea084be1",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/b620437c768fd88dcd6a90d45577c0b2ea084be1/comments",
        "author": {
          "login": "ZixuanJiang",
          "id": 34562278,
          "node_id": "MDQ6VXNlcjM0NTYyMjc4",
          "avatar_url": "https://avatars.githubusercontent.com/u/34562278?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/ZixuanJiang",
          "html_url": "https://github.com/ZixuanJiang",
          "followers_url": "https://api.github.com/users/ZixuanJiang/followers",
          "following_url": "https://api.github.com/users/ZixuanJiang/following{/other_user}",
          "gists_url": "https://api.github.com/users/ZixuanJiang/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/ZixuanJiang/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/ZixuanJiang/subscriptions",
          "organizations_url": "https://api.github.com/users/ZixuanJiang/orgs",
          "repos_url": "https://api.github.com/users/ZixuanJiang/repos",
          "events_url": "https://api.github.com/users/ZixuanJiang/events{/privacy}",
          "received_events_url": "https://api.github.com/users/ZixuanJiang/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "6a3097bdf4e1f72a0067c7f48bcb6f52fde7ffa4",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/6a3097bdf4e1f72a0067c7f48bcb6f52fde7ffa4",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/6a3097bdf4e1f72a0067c7f48bcb6f52fde7ffa4"
          }
        ]
      },
      {
        "sha": "6a3097bdf4e1f72a0067c7f48bcb6f52fde7ffa4",
        "node_id": "C_kwDOArmXAtoAKDZhMzA5N2JkZjRlMWY3MmEwMDY3YzdmNDhiY2I2ZjUyZmRlN2ZmYTQ",
        "commit": {
          "author": {
            "name": "Quoc Truong",
            "email": "quoct@google.com",
            "date": "2025-08-15T20:28:47Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T20:39:50Z"
          },
          "message": "Create a new ml build container for CUDA 13.0 and CUDNN 9.12\n\nPiperOrigin-RevId: 795590731",
          "tree": {
            "sha": "a048d9ad87e77ca88d3fba3749103e056430fbf9",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/a048d9ad87e77ca88d3fba3749103e056430fbf9"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/6a3097bdf4e1f72a0067c7f48bcb6f52fde7ffa4",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/6a3097bdf4e1f72a0067c7f48bcb6f52fde7ffa4",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/6a3097bdf4e1f72a0067c7f48bcb6f52fde7ffa4",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/6a3097bdf4e1f72a0067c7f48bcb6f52fde7ffa4/comments",
        "author": {
          "login": "quoctruong",
          "id": 4371645,
          "node_id": "MDQ6VXNlcjQzNzE2NDU=",
          "avatar_url": "https://avatars.githubusercontent.com/u/4371645?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/quoctruong",
          "html_url": "https://github.com/quoctruong",
          "followers_url": "https://api.github.com/users/quoctruong/followers",
          "following_url": "https://api.github.com/users/quoctruong/following{/other_user}",
          "gists_url": "https://api.github.com/users/quoctruong/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/quoctruong/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/quoctruong/subscriptions",
          "organizations_url": "https://api.github.com/users/quoctruong/orgs",
          "repos_url": "https://api.github.com/users/quoctruong/repos",
          "events_url": "https://api.github.com/users/quoctruong/events{/privacy}",
          "received_events_url": "https://api.github.com/users/quoctruong/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "c0429ef3ff3bf4f5a05585f0dd6e23cacb543bd9",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c0429ef3ff3bf4f5a05585f0dd6e23cacb543bd9",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/c0429ef3ff3bf4f5a05585f0dd6e23cacb543bd9"
          }
        ]
      },
      {
        "sha": "c0429ef3ff3bf4f5a05585f0dd6e23cacb543bd9",
        "node_id": "C_kwDOArmXAtoAKGMwNDI5ZWYzZmYzYmY0ZjVhMDU1ODVmMGRkNmUyM2NhY2I1NDNiZDk",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T20:28:14Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T20:32:32Z"
          },
          "message": "Internal test change.\n\nPiperOrigin-RevId: 795590559",
          "tree": {
            "sha": "56106b9b6b38500cd25791b0b9b2db5dcb2d692c",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/56106b9b6b38500cd25791b0b9b2db5dcb2d692c"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/c0429ef3ff3bf4f5a05585f0dd6e23cacb543bd9",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c0429ef3ff3bf4f5a05585f0dd6e23cacb543bd9",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/c0429ef3ff3bf4f5a05585f0dd6e23cacb543bd9",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c0429ef3ff3bf4f5a05585f0dd6e23cacb543bd9/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "0343454f4474a93de2a63efbd0c8e2d385b378ec",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/0343454f4474a93de2a63efbd0c8e2d385b378ec",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/0343454f4474a93de2a63efbd0c8e2d385b378ec"
          }
        ]
      },
      {
        "sha": "0343454f4474a93de2a63efbd0c8e2d385b378ec",
        "node_id": "C_kwDOArmXAtoAKDAzNDM0NTRmNDQ3NGE5M2RlMmE2M2VmYmQwYzhlMmQzODViMzc4ZWM",
        "commit": {
          "author": {
            "name": "Zac Mustin",
            "email": "zacmustin@google.com",
            "date": "2025-08-15T19:07:39Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T19:12:23Z"
          },
          "message": "Support topology `platform_id` in PJRT C API.\n\nUses the same approach for client `platform_id` and `platform_name`. Also makes use of the `PlatformName` in [`pjrt_c_api_helpers`](https://github.com/openxla/xla/blob/0a1ffdd22c5254617c4644042f48c54ea2df9e43/xla/pjrt/c/pjrt_c_api_helpers.cc#L1071).\n\nPiperOrigin-RevId: 795562566",
          "tree": {
            "sha": "054239db2c0132f4f78a58a5811ea023071c38aa",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/054239db2c0132f4f78a58a5811ea023071c38aa"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/0343454f4474a93de2a63efbd0c8e2d385b378ec",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/0343454f4474a93de2a63efbd0c8e2d385b378ec",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/0343454f4474a93de2a63efbd0c8e2d385b378ec",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/0343454f4474a93de2a63efbd0c8e2d385b378ec/comments",
        "author": {
          "login": "zacmustin",
          "id": 57930442,
          "node_id": "MDQ6VXNlcjU3OTMwNDQy",
          "avatar_url": "https://avatars.githubusercontent.com/u/57930442?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/zacmustin",
          "html_url": "https://github.com/zacmustin",
          "followers_url": "https://api.github.com/users/zacmustin/followers",
          "following_url": "https://api.github.com/users/zacmustin/following{/other_user}",
          "gists_url": "https://api.github.com/users/zacmustin/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/zacmustin/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/zacmustin/subscriptions",
          "organizations_url": "https://api.github.com/users/zacmustin/orgs",
          "repos_url": "https://api.github.com/users/zacmustin/repos",
          "events_url": "https://api.github.com/users/zacmustin/events{/privacy}",
          "received_events_url": "https://api.github.com/users/zacmustin/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "1cf59fe1e5ef63adc66a6d5fd49dc18e7ea128fd",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/1cf59fe1e5ef63adc66a6d5fd49dc18e7ea128fd",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/1cf59fe1e5ef63adc66a6d5fd49dc18e7ea128fd"
          }
        ]
      },
      {
        "sha": "1cf59fe1e5ef63adc66a6d5fd49dc18e7ea128fd",
        "node_id": "C_kwDOArmXAtoAKDFjZjU5ZmUxZTVlZjYzYWRjNjZhNmQ1ZmQ0OWRjMThlN2VhMTI4ZmQ",
        "commit": {
          "author": {
            "name": "Michael Whittaker",
            "email": "mwhittaker@google.com",
            "date": "2025-08-15T17:13:48Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T17:21:10Z"
          },
          "message": "Remove unused `SetDeviceAggregationFunction` function.\n\nPiperOrigin-RevId: 795519108",
          "tree": {
            "sha": "b02916e34db6f286dfc26eb104f68c67c36698ce",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/b02916e34db6f286dfc26eb104f68c67c36698ce"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/1cf59fe1e5ef63adc66a6d5fd49dc18e7ea128fd",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/1cf59fe1e5ef63adc66a6d5fd49dc18e7ea128fd",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/1cf59fe1e5ef63adc66a6d5fd49dc18e7ea128fd",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/1cf59fe1e5ef63adc66a6d5fd49dc18e7ea128fd/comments",
        "author": {
          "login": "mwhittaker",
          "id": 3654277,
          "node_id": "MDQ6VXNlcjM2NTQyNzc=",
          "avatar_url": "https://avatars.githubusercontent.com/u/3654277?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/mwhittaker",
          "html_url": "https://github.com/mwhittaker",
          "followers_url": "https://api.github.com/users/mwhittaker/followers",
          "following_url": "https://api.github.com/users/mwhittaker/following{/other_user}",
          "gists_url": "https://api.github.com/users/mwhittaker/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/mwhittaker/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/mwhittaker/subscriptions",
          "organizations_url": "https://api.github.com/users/mwhittaker/orgs",
          "repos_url": "https://api.github.com/users/mwhittaker/repos",
          "events_url": "https://api.github.com/users/mwhittaker/events{/privacy}",
          "received_events_url": "https://api.github.com/users/mwhittaker/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "79307d0f596dda1e90d13a9e62f94288c98fea8c",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/79307d0f596dda1e90d13a9e62f94288c98fea8c",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/79307d0f596dda1e90d13a9e62f94288c98fea8c"
          }
        ]
      },
      {
        "sha": "79307d0f596dda1e90d13a9e62f94288c98fea8c",
        "node_id": "C_kwDOArmXAtoAKDc5MzA3ZDBmNTk2ZGRhMWU5MGQxM2E5ZTYyZjk0Mjg4Yzk4ZmVhOGM",
        "commit": {
          "author": {
            "name": "Matthias Kramm",
            "email": "kramm@google.com",
            "date": "2025-08-15T16:46:52Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T16:51:34Z"
          },
          "message": "Run OrderForProgramKeyPass before EmbeddingProgramKeyPass.\n\nPiperOrigin-RevId: 795509042",
          "tree": {
            "sha": "2f4e58805909e4e0670dc4d3588f1038cc149f3c",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/2f4e58805909e4e0670dc4d3588f1038cc149f3c"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/79307d0f596dda1e90d13a9e62f94288c98fea8c",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/79307d0f596dda1e90d13a9e62f94288c98fea8c",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/79307d0f596dda1e90d13a9e62f94288c98fea8c",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/79307d0f596dda1e90d13a9e62f94288c98fea8c/comments",
        "author": {
          "login": "matthiaskramm",
          "id": 306087,
          "node_id": "MDQ6VXNlcjMwNjA4Nw==",
          "avatar_url": "https://avatars.githubusercontent.com/u/306087?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/matthiaskramm",
          "html_url": "https://github.com/matthiaskramm",
          "followers_url": "https://api.github.com/users/matthiaskramm/followers",
          "following_url": "https://api.github.com/users/matthiaskramm/following{/other_user}",
          "gists_url": "https://api.github.com/users/matthiaskramm/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/matthiaskramm/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/matthiaskramm/subscriptions",
          "organizations_url": "https://api.github.com/users/matthiaskramm/orgs",
          "repos_url": "https://api.github.com/users/matthiaskramm/repos",
          "events_url": "https://api.github.com/users/matthiaskramm/events{/privacy}",
          "received_events_url": "https://api.github.com/users/matthiaskramm/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "60056508054e74c5efb29fe7cdae8d753b64fb44",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/60056508054e74c5efb29fe7cdae8d753b64fb44",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/60056508054e74c5efb29fe7cdae8d753b64fb44"
          }
        ]
      },
      {
        "sha": "60056508054e74c5efb29fe7cdae8d753b64fb44",
        "node_id": "C_kwDOArmXAtoAKDYwMDU2NTA4MDU0ZTc0YzVlZmIyOWZlN2NkYWU4ZDc1M2I2NGZiNDQ",
        "commit": {
          "author": {
            "name": "Eugene Zhulenev",
            "email": "ezhulenev@google.com",
            "date": "2025-08-15T13:22:59Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T13:27:36Z"
          },
          "message": "[xla:cpu:xnn] Share XnnThreadpool between all XnnFusions in the XLA program\n\nPiperOrigin-RevId: 795453071",
          "tree": {
            "sha": "5f878950dcbd8cc7b93df662e93d0ce5e8e816e0",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/5f878950dcbd8cc7b93df662e93d0ce5e8e816e0"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/60056508054e74c5efb29fe7cdae8d753b64fb44",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/60056508054e74c5efb29fe7cdae8d753b64fb44",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/60056508054e74c5efb29fe7cdae8d753b64fb44",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/60056508054e74c5efb29fe7cdae8d753b64fb44/comments",
        "author": {
          "login": "ezhulenev",
          "id": 1174378,
          "node_id": "MDQ6VXNlcjExNzQzNzg=",
          "avatar_url": "https://avatars.githubusercontent.com/u/1174378?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/ezhulenev",
          "html_url": "https://github.com/ezhulenev",
          "followers_url": "https://api.github.com/users/ezhulenev/followers",
          "following_url": "https://api.github.com/users/ezhulenev/following{/other_user}",
          "gists_url": "https://api.github.com/users/ezhulenev/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/ezhulenev/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/ezhulenev/subscriptions",
          "organizations_url": "https://api.github.com/users/ezhulenev/orgs",
          "repos_url": "https://api.github.com/users/ezhulenev/repos",
          "events_url": "https://api.github.com/users/ezhulenev/events{/privacy}",
          "received_events_url": "https://api.github.com/users/ezhulenev/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "c426951a52545e7bb289752e2f473b91174d4699",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c426951a52545e7bb289752e2f473b91174d4699",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/c426951a52545e7bb289752e2f473b91174d4699"
          }
        ]
      },
      {
        "sha": "c426951a52545e7bb289752e2f473b91174d4699",
        "node_id": "C_kwDOArmXAtoAKGM0MjY5NTFhNTI1NDVlN2JiMjg5NzUyZTJmNDczYjkxMTc0ZDQ2OTk",
        "commit": {
          "author": {
            "name": "Adrian Kuegel",
            "email": "akuegel@google.com",
            "date": "2025-08-15T13:07:18Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T13:12:23Z"
          },
          "message": "Reverts dd63cc786645f1b8d918957b938cc8fe192e624f\n\nPiperOrigin-RevId: 795449999",
          "tree": {
            "sha": "c35aae684b5fb683bc7bdc68d5acc15bc1acd241",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/c35aae684b5fb683bc7bdc68d5acc15bc1acd241"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/c426951a52545e7bb289752e2f473b91174d4699",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c426951a52545e7bb289752e2f473b91174d4699",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/c426951a52545e7bb289752e2f473b91174d4699",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c426951a52545e7bb289752e2f473b91174d4699/comments",
        "author": {
          "login": "akuegel",
          "id": 14309772,
          "node_id": "MDQ6VXNlcjE0MzA5Nzcy",
          "avatar_url": "https://avatars.githubusercontent.com/u/14309772?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/akuegel",
          "html_url": "https://github.com/akuegel",
          "followers_url": "https://api.github.com/users/akuegel/followers",
          "following_url": "https://api.github.com/users/akuegel/following{/other_user}",
          "gists_url": "https://api.github.com/users/akuegel/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/akuegel/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/akuegel/subscriptions",
          "organizations_url": "https://api.github.com/users/akuegel/orgs",
          "repos_url": "https://api.github.com/users/akuegel/repos",
          "events_url": "https://api.github.com/users/akuegel/events{/privacy}",
          "received_events_url": "https://api.github.com/users/akuegel/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "7b869df025981270971aeaf9c84dd65b1f83759d",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/7b869df025981270971aeaf9c84dd65b1f83759d",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/7b869df025981270971aeaf9c84dd65b1f83759d"
          }
        ]
      },
      {
        "sha": "7b869df025981270971aeaf9c84dd65b1f83759d",
        "node_id": "C_kwDOArmXAtoAKDdiODY5ZGYwMjU5ODEyNzA5NzFhZWFmOWM4NGRkNjViMWY4Mzc1OWQ",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T12:05:19Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T12:16:35Z"
          },
          "message": "Rollback of PR #30183\nRoll back PR #30183 as it breaks internal tests.\n\nReverts 839d5cbc232dc3edb83e79cadae3d4231d3b894d\n\nPiperOrigin-RevId: 795435986",
          "tree": {
            "sha": "788998634cce18a0cd847742cb05d0aea72ea328",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/788998634cce18a0cd847742cb05d0aea72ea328"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/7b869df025981270971aeaf9c84dd65b1f83759d",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/7b869df025981270971aeaf9c84dd65b1f83759d",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/7b869df025981270971aeaf9c84dd65b1f83759d",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/7b869df025981270971aeaf9c84dd65b1f83759d/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "7568edd6454687b2b8731b78bef1d18ade0f539e",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/7568edd6454687b2b8731b78bef1d18ade0f539e",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/7568edd6454687b2b8731b78bef1d18ade0f539e"
          }
        ]
      },
      {
        "sha": "7568edd6454687b2b8731b78bef1d18ade0f539e",
        "node_id": "C_kwDOArmXAtoAKDc1NjhlZGQ2NDU0Njg3YjJiODczMWI3OGJlZjFkMThhZGUwZjUzOWU",
        "commit": {
          "author": {
            "name": "Eugene Zhulenev",
            "email": "ezhulenev@google.com",
            "date": "2025-08-15T12:02:29Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T12:07:18Z"
          },
          "message": "[xla] Update xnnpack version\n\nPiperOrigin-RevId: 795435333",
          "tree": {
            "sha": "f15283987260df7e89961736827d7ef481a7de7d",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/f15283987260df7e89961736827d7ef481a7de7d"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/7568edd6454687b2b8731b78bef1d18ade0f539e",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/7568edd6454687b2b8731b78bef1d18ade0f539e",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/7568edd6454687b2b8731b78bef1d18ade0f539e",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/7568edd6454687b2b8731b78bef1d18ade0f539e/comments",
        "author": {
          "login": "ezhulenev",
          "id": 1174378,
          "node_id": "MDQ6VXNlcjExNzQzNzg=",
          "avatar_url": "https://avatars.githubusercontent.com/u/1174378?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/ezhulenev",
          "html_url": "https://github.com/ezhulenev",
          "followers_url": "https://api.github.com/users/ezhulenev/followers",
          "following_url": "https://api.github.com/users/ezhulenev/following{/other_user}",
          "gists_url": "https://api.github.com/users/ezhulenev/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/ezhulenev/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/ezhulenev/subscriptions",
          "organizations_url": "https://api.github.com/users/ezhulenev/orgs",
          "repos_url": "https://api.github.com/users/ezhulenev/repos",
          "events_url": "https://api.github.com/users/ezhulenev/events{/privacy}",
          "received_events_url": "https://api.github.com/users/ezhulenev/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "7230b7edc2345a144d3760cdf84da159012eca80",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/7230b7edc2345a144d3760cdf84da159012eca80",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/7230b7edc2345a144d3760cdf84da159012eca80"
          }
        ]
      },
      {
        "sha": "7230b7edc2345a144d3760cdf84da159012eca80",
        "node_id": "C_kwDOArmXAtoAKDcyMzBiN2VkYzIzNDVhMTQ0ZDM3NjBjZGY4NGRhMTU5MDEyZWNhODA",
        "commit": {
          "author": {
            "name": "A. Unique TensorFlower",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T11:38:59Z"
          },
          "committer": {
            "name": "TensorFlower Gardener",
            "email": "gardener@tensorflow.org",
            "date": "2025-08-15T11:44:16Z"
          },
          "message": "Add unit tests for named computations inside manual computations especially the ones without manual axes.\n\nPiperOrigin-RevId: 795430373",
          "tree": {
            "sha": "0c725a83ba54af4085dd31e461b09f00928aba5a",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/git/trees/0c725a83ba54af4085dd31e461b09f00928aba5a"
          },
          "url": "https://api.github.com/repos/tensorflow/tensorflow/git/commits/7230b7edc2345a144d3760cdf84da159012eca80",
          "comment_count": 0,
          "verification": {
            "verified": false,
            "reason": "unsigned",
            "signature": null,
            "payload": null,
            "verified_at": null
          }
        },
        "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/7230b7edc2345a144d3760cdf84da159012eca80",
        "html_url": "https://github.com/tensorflow/tensorflow/commit/7230b7edc2345a144d3760cdf84da159012eca80",
        "comments_url": "https://api.github.com/repos/tensorflow/tensorflow/commits/7230b7edc2345a144d3760cdf84da159012eca80/comments",
        "author": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "committer": {
          "login": "tensorflower-gardener",
          "id": 17151892,
          "node_id": "MDQ6VXNlcjE3MTUxODky",
          "avatar_url": "https://avatars.githubusercontent.com/u/17151892?v=4",
          "gravatar_id": "",
          "url": "https://api.github.com/users/tensorflower-gardener",
          "html_url": "https://github.com/tensorflower-gardener",
          "followers_url": "https://api.github.com/users/tensorflower-gardener/followers",
          "following_url": "https://api.github.com/users/tensorflower-gardener/following{/other_user}",
          "gists_url": "https://api.github.com/users/tensorflower-gardener/gists{/gist_id}",
          "starred_url": "https://api.github.com/users/tensorflower-gardener/starred{/owner}{/repo}",
          "subscriptions_url": "https://api.github.com/users/tensorflower-gardener/subscriptions",
          "organizations_url": "https://api.github.com/users/tensorflower-gardener/orgs",
          "repos_url": "https://api.github.com/users/tensorflower-gardener/repos",
          "events_url": "https://api.github.com/users/tensorflower-gardener/events{/privacy}",
          "received_events_url": "https://api.github.com/users/tensorflower-gardener/received_events",
          "type": "User",
          "user_view_type": "public",
          "site_admin": false
        },
        "parents": [
          {
            "sha": "c4afcbcba8d3a010de31584a8fe96e262d7b0ab3",
            "url": "https://api.github.com/repos/tensorflow/tensorflow/commits/c4afcbcba8d3a010de31584a8fe96e262d7b0ab3",
            "html_url": "https://github.com/tensorflow/tensorflow/commit/c4afcbcba8d3a010de31584a8fe96e262d7b0ab3"
          }
        ]
      }
    ]
""".trimIndent()