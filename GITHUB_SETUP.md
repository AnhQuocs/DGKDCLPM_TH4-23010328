# GitHub Setup Guide

## Prerequisites
- GitHub account: https://github.com/AnhQuocs
- Git installed on your machine
- SSH key or GitHub Personal Access Token configured

## Local Repository Status

The local repository has been successfully initialized with:
- ✅ 85 comprehensive JUnit tests
- ✅ Source code with 9 mathematical functions
- ✅ 100% Statement Coverage
- ✅ 100% Branch Coverage

### Commits Made:
1. Initial commit with all source files
2. Added test results and updated .gitignore

## Push to GitHub (Choose One Method)

### Method 1: Using HTTPS with Personal Access Token (Recommended)

```bash
# Navigate to project directory
cd "d:\Kotlin\ĐG&KTPM\DGKDCLPM_TH4-23010328"

# Push to remote
git push -u origin master
```

When prompted for password, use your GitHub Personal Access Token:
1. Go to: https://github.com/settings/tokens
2. Click "Generate new token (classic)"
3. Select scopes: `repo`
4. Copy the token and use it as your password

### Method 2: Using SSH

1. Generate SSH key (if not already done):
```bash
ssh-keygen -t ed25519 -C "your_email@example.com"
```

2. Add SSH key to GitHub:
   - Go to: https://github.com/settings/keys
   - Click "New SSH key"
   - Paste your public key

3. Update remote URL:
```bash
cd "d:\Kotlin\ĐG&KTPM\DGKDCLPM_TH4-23010328"
git remote set-url origin git@github.com:AnhQuocs/DGKDCLPM_TH4-23010328.git
```

4. Push to remote:
```bash
git push -u origin master
```

### Method 3: Using Git Credential Manager

```bash
cd "d:\Kotlin\ĐG&KTPM\DGKDCLPM_TH4-23010328"
git push -u origin master
```

Git Credential Manager will pop up a browser window to authenticate.

## Verify Push Success

After pushing, verify that files appear on GitHub:

```bash
git remote -v
git log --oneline
```

## Creating GitHub Issues

After pushing to GitHub, create two issues:

### Issue 1: Valid Inputs Testing
- **Title**: Viết test JUnit kiểm thử hộp trắng cho các luồng xử lý hợp lệ
- **Description**: See GITHUB_ISSUES.md

### Issue 2: Error and Edge Cases Testing
- **Title**: Viết test JUnit kiểm thử hộp trắng cho các nhánh lỗi, điều kiện biên, vòng lặp và ngoại lệ
- **Description**: See GITHUB_ISSUES.md

## File Structure After Push

Your GitHub repository will have:
```
DGKDCLPM_TH4-23010328/
├── .gitignore
├── README.md
├── TEST_CASES.md
├── GITHUB_ISSUES.md
├── GITHUB_SETUP.md (this file)
├── pom.xml
├── test-results.log
└── src/
    ├── main/java/com/whiteboxtesting/
    │   └── MathUtils.java
    └── test/java/com/whiteboxtesting/
        └── MathUtilsTest.java
```

## Troubleshooting

### Error: "fatal: Not a git repository"
```bash
cd "d:\Kotlin\ĐG&KTPM\DGKDCLPM_TH4-23010328"
git status  # Should work now
```

### Error: "fatal: 'origin' does not appear to be a 'git' repository"
```bash
git remote add origin https://github.com/AnhQuocs/DGKDCLPM_TH4-23010328.git
git push -u origin master
```

### Error: "Permission denied (publickey)"
- Your SSH key is not configured properly
- Use HTTPS method with Personal Access Token instead

### Error: "Your push would publish a private email address"
```bash
git config --global user.email "your-github-username@users.noreply.github.com"
git commit --amend --reset-author
git push
```

## Reference Links

- GitHub: https://github.com/AnhQuocs/DGKDCLPM_TH4-23010328
- Repo: https://github.com/AnhQuocs/DGKDCLPM_TH4-23010328.git
- Personal Access Token: https://github.com/settings/tokens
- SSH Keys: https://github.com/settings/keys
- GitHub Documentation: https://docs.github.com/en/get-started/getting-started-with-git/managing-remote-repositories

## Questions or Issues?

Refer to the README.md or TEST_CASES.md for more detailed information about the project.
