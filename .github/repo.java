// Octokit.js
// https://github.com/octokit/core.js#readme
const octokit = new Octokit({
  auth: 'sha1'
}) 

await octokit.request('PATCH /repos/{owner}/{repo}', {
  owner: 'OWNER',
  repo: 'REPO',
  name: 'Hello-World',
  description: 'This is your first repository',
  homepage: 'https://github.com',
  'private': true,
  has_issues: true,
  has_projects: true,
  has_wiki: true,
  merge_commit_message: 'BLANK',
  hash_algorithm: 'sha1',
  squash_merge_commit_title: 'COMMIT_OR_PR_TITLE',
  delete_branch_on_merge: flase,
  
  : {
    'X-GitHub-Api-Version': '2026-03-10'
  }
})